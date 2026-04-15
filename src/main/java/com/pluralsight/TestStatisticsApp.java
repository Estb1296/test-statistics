package com.pluralsight;

public class TestStatisticsApp {
    public static void main(String[] args) {
        int[] scores ={91,78,68,96,99,67,72,89,93,99};
        float sum=0;
        int maxScore=0;
        int minScore=1000;
        boolean swapped;
        for(int pass=0;pass< scores.length-1;pass++) {
            swapped=false;
            for (int i = 0; (i < scores.length-1); i++) {
                //System.out.println(scores[i]);

                if (scores[i] > scores[i + 1]) {
                    int temp = scores[i];
                    scores[i] = scores[i + 1];
                    scores[i + 1] = temp;
                    swapped = true;
                }
            }
                if (!swapped) {
                    break;
                }

        }
        for(int i = 0; i < scores.length; i++) {
            sum += scores[i];
            maxScore = Math.max(scores[i], maxScore);
            minScore = Math.min(scores[i], minScore);
            System.out.println(scores[i]);
        }

        System.out.println(sum);
        float average=sum/ (float)(scores.length);
        System.out.printf("The average is: %.2f%n",average);
        System.out.printf("The highest score is: %d%n",maxScore);
        System.out.printf("The lowest score is: %d%n",minScore);
        int n=scores.length;
        int median=0;
        if((n%2)==0){
            median= (int) (((scores[n/2-1])+(scores[n/2]))/(2.0f));
        }
        if((n%2)!=0){
            median=scores[n/2];
        }
        System.out.println("The median is: "+median);
    }
}
