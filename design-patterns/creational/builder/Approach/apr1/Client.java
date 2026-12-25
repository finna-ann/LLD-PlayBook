package Creational.Builder.Approach.apr1;

public class Client {
    public static void main(String[] args) {
        UserExamParameters params = new UserExamParameters();
        params.eng = 45;
        params.math = 58;
        params.chem = 53;
        params.name = "ann";

        try {
            UserExam exam = new UserExam(params);
            exam.getEng();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
