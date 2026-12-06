package Lote5;

import java.util.Arrays;

public class ThirdMaximumNumber {
    public int thirdMax(int[] nums) {
        int cont=0;
        for(int i=0;i<nums.length-1;i++) {
            for(int j=i+1;j<nums.length;j++) {
                if(nums[i]==nums[j]) {
                    cont++;
                    break;
                }
            }
        }
        int[] nuevo=new int[nums.length-cont];
        int n=0;
        boolean est=false;
        for(int i=0;i<nums.length;i++) {
            est=false;
            for(int j=0;j<n;j++) {
                if(nuevo[j]==nums[i]) {
                    est=true;
                    break;
                }
            }
            if(est==false) {
                nuevo[n]=nums[i];
                n++;
            }
        }
        Arrays.sort(nuevo);
        if(nuevo.length<3) return nuevo[nuevo.length-1];
        return nuevo[nuevo.length-3];
    }
}
