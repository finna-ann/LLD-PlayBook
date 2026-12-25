package Creational.Builder.Approach.apr2;

public class Client {
    public static void main(String[] args) {
        UserExam userExam;
        try {
          userExam = UserExam.getBuilder()
                  .setName("ann")
                  .setEng(37)
                  .setMath(45)
                  .setChem(43)
                  .build();

          UserExam userExam1 = UserExam.getBuilder().build();
            System.out.println("Wait");
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
