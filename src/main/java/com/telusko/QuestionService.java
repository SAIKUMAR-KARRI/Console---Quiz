package com.telusko;

import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];
    String[] answers = new String[5];

    public QuestionService() {
        questions[0] = new Question(1, "size of int", "1", "2", "4", "3", "4");
        questions[1] = new Question(2, "size of char", "1", "2", "4", "3", "2");
        questions[2] = new Question(3, "size of float", "1", "2", "4", "3", "4");
        questions[3] = new Question(4, "size of double", "1", "2", "4", "8", "8");
        questions[4] = new Question(5, "size of short", "1", "2", "4", "3", "2");

    }
    int i = 0;
    public void playQuiz(){
        for(Question q:questions){
            System.out.println("Question no: " +q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());

            Scanner sc = new Scanner(System.in);
            answers[i] = sc.nextLine();
            i++;
        }
//        System.out.println("The selected answers are:");
        int score = 0;
        for(int j=0;j<5;j++){
            if(answers[j].equals(questions[j].getAnswer())){
                score++;
            }
        }
        System.out.println("Final score is: "+score);
    }
}
