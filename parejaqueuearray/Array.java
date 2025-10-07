/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Array {
    public class StudentArray {
      public static class Student {
        private String id ;
        private String name ;
        private String program ;

            public Student(String id, String name, String program) {
                this.id = id;
                this.name = name;
                this.program = program;
            }

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
                System.out.println(" ");
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getProgram() {
                return program;
            }

            public void setProgram(String program) {
                this.program = program;
            }

            @Override
            protected void finalize() throws Throwable {
                
            }

      
       }
                
    
   

