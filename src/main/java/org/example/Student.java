package org.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;

public class Student {
   private String id;
   private String name;
   private double chinese,math,english;

   public  Student(String id,String name,double chinese,double math,double  english){
   this.id =id;
   this.name=name;
   this.chinese=chinese;
   this.math=math;
   this.english=english;
   }

   public String getId() {
      return id;
   }

   public String getName() {
      return name;
   }
   public double getChinese() {
      return chinese;
   }

   public double getMath() {
      return math;
   }
   public double getEnglish() {
      return english;
   }
   public double getTotal() {
      return chinese+math+english;
   }
   public double getAverage() {
      return (chinese+math+english)/3;
   }
   public void setChinese(double chinese){
   this.chinese = chinese;
   }
   public void setMath(double math){
   this.math = math;
   }
   public void setEnglish(double english){
   this.english = english;
   }
   @Override
   public String toString() {
      return "Student [id=" + id + ", name=" + name + ", chinese=" + chinese + ", math=" + math + ", english=" + english
            +"总分"+ getTotal() +", 平均分"+ getAverage() + "]";
   }
   public String toLine(){
      return id + "," + name + "," + chinese + "," + math + "," + english;
   }

   public static Student fromLine(String line){
        String[] p=line.split(",");
        if(p.length!=5){
            throw new IllegalArgumentException("数据格式错误"+line);

        }
        return new Student(p[0],p[1],Double.parseDouble(p[2]),Double.parseDouble(p[3]),Double.parseDouble(p[4]));
   }




}

