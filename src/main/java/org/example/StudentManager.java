package org.example;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class StudentManager {
    private static  final String FILE="students.txt";
   private final List<Student> students = new ArrayList<Student>();
   private final Scanner sc = new Scanner(System.in);
   public void start(){
        load();
       while(true){
           printMenu();
           int choice;
           choice=readInt( "请输入你的选择：");
           switch (choice){
               case 1: listStudents(); break;
               case 2: addStudents(); break;
               case 3: findStudents();break;
               case 4: updateStudents(); break;
               case 5: deleteStudents(); break;
               case 6: sortStudents(); break;
               case 7: countStudents(); break;
               case 0:
                   save();
                   System.out.println("退出系统");
                   return;
               default:
                   System.out.println("无效的选择");
           }
       }
   }
    private  void printMenu(){
        System.out.println("学生信息管理系统");
        System.out.println("1.查看所有学生信息");
        System.out.println("2.添加学生信息");
        System.out.println("3.查询学生信息");
        System.out.println("4.修改学生信息");
        System.out.println("5.删除学生信息");
        System.out.println("6.排序学生信息");
        System.out.println("7.统计学生信息");
        System.out.println("0.退出系统");
    }
    private void listStudents(){
        if(students.isEmpty()){
            System.out.println("没有学生信息");
            return;
        }
        for(Student s : students){
            System.out.println(s);
        }
        System.out.println("一共"+students.size()+"条记录");
    }
    private void addStudents(){
        String id = readString( "请输入学号：");
        for(Student s : students){
            if(s.getId().equals(id)) {
                System.out.println("学号已存在");
                return;
            }
        }
        System.out.println("姓名");
        String name = readString("请输入姓名：");
        System.out.println("语文");
        double chinese = readScore("语文");
        System.out.println("数学");
        double math = readScore("数学");
        System.out.println("英语");
        double english = readScore("英语");
        students.add(new Student(id, name,chinese, math, english));
        System.out.println("添加成功");
    }
    private void findStudents(){
        System.out.println("请输入学号");
        String id = readString("请输入学号：");
        for(Student s : students){
            if(s.getId().equals(id)){
                System.out.println(s);
                return;
            }
        }
        System.out.println("没有找到该学生");
    }

    private void updateStudents(){
        String id = readString("请输入学号：");
        Student target = null;
        for(Student s : students){
            if(s.getId().equals(id)){
                target = s;
                break;
            }
        }
        if(target == null){
            System.out.println("没有找到该学生");
            return;
        }
        System.out.println("当前信息"+target);
        System.out.println("请输入新的语文信息");
        target.setChinese(readScore("语文"));
        System.out.println("请输入新的数学信息");
        target.setMath(readScore("数学"));
        System.out.println("请输入新的英语信息");
        target.setEnglish(readScore("英语"));
        System.out.println("修改成功");

    }
    private void deleteStudents(){
        String id = readString("请输入学号：");
        Student target = null;
        for(Student s : students){
            if(s.getId().equals(id)){
                target = s;
                break;
            }
        }
        if(target==null){
            System.out.println("没有找到该学生");
            return;
        }
        System.out.println("确认删除"+target.getName()+"吗？(y/n)");
        String choice = sc.nextLine().trim();
        if(!choice.equalsIgnoreCase("y")){
            System.out.println("取消删除");
            return;
        }
        students.removeIf(s->s.getId().equals(id));
        System.out.println("删除成功");
    }
    private void sortStudents(){
        if(students.isEmpty()){
            System.out.println("没有学生信息");
            return;
        }
        students.sort(Comparator.comparingDouble(Student::getTotal).reversed());
        System.out.println("排序结果");
        listStudents();
    }
    private void countStudents(){
        if(students.isEmpty()){
            System.out.println("没有学生信息");
            return;
        }
        long n=students.size();

        double avgChinese=students.stream().mapToDouble(Student::getChinese).average().orElse(0);
        double avgMath=students.stream().mapToDouble(Student::getMath).average().orElse(0);
        double avgEnglish=students.stream().mapToDouble(Student::getEnglish).average().orElse(0);
        double avgTotal=students.stream().mapToDouble(Student::getTotal).average().orElse(0);
        Student best=students.stream()
                .max(Comparator.comparingDouble(Student::getTotal))
                .orElse(null);
        long passCount=students.stream()
                .filter(s->s.getAverage()>=60)
                .count();

        System.out.println("-----统计结果-----");
        System.out.printf("学生人数: %d%n", n);
        System.out.printf("语文平均分: %.2f%n", avgChinese);
        System.out.printf("数学平均分: %.2f%n", avgMath);
        System.out.printf("英语平均分: %.2f%n", avgEnglish);
        System.out.printf("总分平均值: %.2f%n", avgTotal);
        System.out.printf("总分最高者: %s (%s) 总分 %.1f%n", best.getName(), best.getId(), best.getTotal());
        System.out.printf("及格率(平均分>=60): %.1f%%%n", passCount * 100.0 / n);
    }
    private void save(){
        System.out.println("写入路径"+new File(FILE).getAbsolutePath());
        try(BufferedWriter bw=new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(FILE),"UTF-8")
        )){
            for(Student s:students){
                bw.write(s.toLine());
                bw.newLine();
            }
            System.out.println("保存成功"+students.size()+"条数据");
        }catch(Exception e){
            System.out.println("保存失败");
            e.printStackTrace();
        }
    }
    private void load(){
        File f=new File(FILE);
        if(!f.exists()){
            return;
        }
        try(BufferedReader br=new BufferedReader(new InputStreamReader(new FileInputStream(f),"UTF-8"))){
            String line;
            while((line=br.readLine())!=null){
                line=line.trim();
                if(line.isEmpty())  continue;
                try {
                    students.add(Student.fromLine(line));
                } catch(Exception e){
                    System.out.println("跳过一行无法解析的数据"+line);
                    e.printStackTrace();
                }
            }
            System.out.println("加载成功"+students.size()+"条数据");
        }catch(Exception e){
            System.out.println("加载失败");
            e.printStackTrace();
        }

    }
    private String readString (String prompt){
        while(true){
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if(!line.isEmpty())  return line;
            System.out.println("输入不能为空");
        }
    }
    private int readInt (String prompt){
        while(true){
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("输入无效，请重新输入");
            }
        }
    }
    private double readScore( String subject) {
        while(true){
            System.out.print("请输入"+subject+"成绩（0-150）");
            String line = sc.nextLine().trim();
            try {
                double score = Double.parseDouble(line);
                if(score<0||score>150){
                    System.out.println("输入无效，请重新输入");
                    continue;
                }
                return score;
            } catch (NumberFormatException e) {
                System.out.println("输入无效，请重新输入");
            }
        }
    }
}
