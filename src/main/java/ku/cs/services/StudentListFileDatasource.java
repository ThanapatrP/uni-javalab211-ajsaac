package ku.cs.services;

import ku.cs.models.Student;
import ku.cs.models.StudentList;

import javax.crypto.spec.PSource;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class StudentListFileDatasource implements Datasource<StudentList>{
    private String directoryName;
    private String fileName;

    public StudentListFileDatasource(String directoryName, String fileName) {
        this.directoryName = directoryName;
        this.fileName = fileName;
        checkFileIsExisted();
    }

    private void checkFileIsExisted(){
        File file = new File(directoryName);
        if(!file.exists()){
            file.mkdirs();
        }

        file = new File(directoryName + File.separator + fileName);

        if(!file.exists()){
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("ERR: cannot create file. - " + file.getPath());
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public StudentList readData() {
        StudentList studentList = new StudentList();

        File file = new File(directoryName + File.separator + fileName);

        FileInputStream fileInputStream = null; // obj for reading file

        try {
            fileInputStream = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            System.out.println("ERR: cannot read file - " + file.getPath());
            throw new RuntimeException(e);
        }

        InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);

        BufferedReader buffer = new BufferedReader(inputStreamReader);

        String line = "";
        try {
            // ใช้ while loop เพื่ออ่านข้อมูลรอบละบรรทัด
            while ( (line = buffer.readLine()) != null ){
                // ถ้าเป็นบรรทัดว่าง ให้ข้าม
                if (line.equals("")) continue;

                // แยกสตริงด้วย ,
                String[] data = line.split(",");

                // อ่านข้อมูลตาม index แล้วจัดการประเภทของข้อมูลให้เหมาะสม
                String id = data[0].trim();
                String name = data[1].trim();
                double score = Double.parseDouble(data[2].trim());

                // เพิ่มข้อมูลลงใน list
                studentList.addNewStudent(id, name, score);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return studentList;
    }

    @Override
    public void writeData(StudentList data) { //sum - ไม่ได้นั่ง edit ที่ละตัวในไฟล์ แต่เขียนทับใหม่เลย
        String filePath = directoryName + File.separator + fileName;
        File file = new File(filePath);

        // เตรียม object ที่ใช้ในการเขียนไฟล์
        FileOutputStream fileOutputStream = null;

        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(
                fileOutputStream,
                StandardCharsets.UTF_8
        );
        BufferedWriter buffer = new BufferedWriter(outputStreamWriter);

        try {
            // สร้าง csv ของ Student และเขียนลงในไฟล์ทีละบรรทัด
            for (Student student : data.getStudents()) {
                String line = student.getId() + "," + student.getName() + "," + student.getScore();
                buffer.append(line);
                buffer.append("\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                buffer.flush();
                buffer.close(); //******** ต้องปิดเสมอ ไม่งั้นโปรแกรมอื่นจะเปิดไม่ได้
            }
            catch (IOException e){
                throw new RuntimeException(e);
            }
        }
    }
}
