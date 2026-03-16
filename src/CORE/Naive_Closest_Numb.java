package CORE;

public class Naive_Closest_Numb {
        static int ClosNumb(int n, int m){
            int closest=0;
            int minDiffer=Integer.MAX_VALUE;

            for(int i=n-Math.abs(m); i<=n+Math.abs(m); i++){
                if(i % m == 0){
                    int diff=Math.abs(i-n);

                    if(minDiffer > diff || minDiffer == diff && Math.abs(i)> Math.abs(closest)){
                        closest=i;
                        minDiffer=Math.abs(diff);
                    }
                }
            }
            return closest;
        }

        public static void main(String args[]){
            int n=14, m=5;

            System.out.println(ClosNumb( n, m));
        }
    }

