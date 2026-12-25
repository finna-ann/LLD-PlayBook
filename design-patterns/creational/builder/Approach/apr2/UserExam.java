package Creational.Builder.Approach.apr2;

import java.security.InvalidParameterException;

public class UserExam {
    private int eng;
    private int math;
    private int chem;
    private String name;

    private UserExam() {
    }

    public static UserExamBuilder getBuilder() {
        return new UserExamBuilder();
    }

    public static class UserExamBuilder {
        private int eng = 35;
        private int math = 42;
        private int chem;
        private String name = "Ann";


        public UserExamBuilder setEng(int eng) {
            this.eng = eng;
            return this;
        }

        public UserExamBuilder setMath(int math) {
            this.math = math;
            return this;
        }

        public UserExamBuilder setChem(int chem) {
            this.chem = chem;
            return this;
        }

        public UserExamBuilder setName(String name){
            this.name = name;
            return this;
        }

        public UserExam build() {
            if (eng > 100 || math > 100 || chem > 100 || chem < 0 || eng < 0 || math < 0) {
                throw new InvalidParameterException("Invalid user exam parameters");
            }
            if (name.startsWith("0")) {
                throw new InvalidParameterException("Invalid user exam parameters");
            }

            UserExam userExam = new UserExam();
            userExam.eng = this.eng;
            userExam.math = this.math;
            userExam.chem = this.chem;
            userExam.name = this.name;
            return userExam;
        }
    }
}
