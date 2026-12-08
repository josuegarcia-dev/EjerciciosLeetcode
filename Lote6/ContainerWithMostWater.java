package Lote6;

public class ContainerWithMostWater {
	public int maxArea(int[] height) {
        int max=0;
      for(int i=0;i<height.length-1;i++){
        for(int j=i+1;j<height.length;j++){
            if(height[i]>=height[j]&&max<height[j]*(j-i)) max=height[j]*(j-i);
            if(height[i]<height[j]&&max<height[i]*(j-i)) max=height[i]*(j-i);
        }
      }
      return max;
    }
}
