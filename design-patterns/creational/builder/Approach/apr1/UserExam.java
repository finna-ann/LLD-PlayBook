package Creational.Builder.Approach.apr1;

import java.security.InvalidParameterException;


public class UserExam {
    private int eng;
    private int math;
    private int chem;
    private String name;

    public UserExam(UserExamParameters params) {
        if (params.eng > 100 || params.math > 100 || params.chem > 100 || params.chem < 0 || params.eng < 0 || params.math < 0) {
            throw new InvalidParameterException("Invalid user exam parameters");
        }
        if (params.name.startsWith("0")) {
            throw new InvalidParameterException("Invalid user exam parameters");
        }
        this.eng = params.eng;
        this.math = params.math;
        this.chem = params.chem;
        this.name = params.name;
    }
        public int getEng(){
            return eng;
        }

        public void setEng(int eng){
            this.eng = eng;
        }

        public int getMath(){
        return math;
        }
        public void setMath(int math){
        this.math = math;
        }

        public int getChem(){
        return chem;
        }

        public void setChem(int chem){
        this.chem = chem;
        }
}
