class Solution{
    public int minimumBuckets(String hamsters){
    
        int food_buckets=0;
        int i=0;
        int n=hamsters.length();
        int last_food_buckets=-2;

        while(i<n){
            char ch=hamsters.charAt(i);
            if(ch=='.'){
                i++;
                continue;
            }
            else if(ch=='H'){

                if(last_food_buckets == i - 1){
                     i++;
                     continue;
            
                };
                if(i+1<n && hamsters.charAt(i+1)=='.'){
                    food_buckets+=1;
                    last_food_buckets=i+1;
                    i++;
                
                }

                else if(i>0 && hamsters.charAt(i-1)=='.'){
                    food_buckets+=1;
                   i++;
                }else {
                    return -1;
                }
                
            }
        
        }
        return food_buckets;
         
        // int count_h=0;

        // int food_buckets=0;
        // int i=0;
        // int n=hamsters.length();

        // int last_h=-1;
        // while(i<n){

        //    char ch=hamsters.charAt(i);

           
        //    if(ch=='H'){
        //         count_h+=1;
        //         if(i>0 &&
        //          hamsters.charAt(i-1)=='H'
        //          &&i+1<n
        //          &&hamsters.charAt(i+1)=='H')
        //          return -1;

        //         if(last_h!=-1 && i-last_h==2){
        //           i++;

        //         }else if(i>0 && i+1==count_h)return -1;
        //         else if(i+1>=n && i>0 &&
        //          hamsters.charAt(i-1)!='.')return -1;
                
        //         else if((i+1>=n && i>0 &&
        //          hamsters.charAt(i-1)=='.') ||
        //           ( i-last_h>1 && i+1<n &&
        //          hamsters.charAt(i-1)=='.' &&
        //           hamsters.charAt(i+1)!='.')){

        //                  food_buckets+=1;
        //                  i+=1;
        //         }
        //         else if(i+1<n && hamsters.charAt(i+1)=='.'){
        //                food_buckets+=1;
        //                last_h=i;
        //                i++;
        //         }else i++;
        //    }else{
        //       i++;
        //    }

        // }
        // return (count_h==hamsters.length())?-1:food_buckets;
    }
}