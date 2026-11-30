package com.azaaza;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class bj_3273 {
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine());

    StringTokenizer st = new StringTokenizer(br.readLine());
    int[] arr = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = Integer.parseInt(st.nextToken());
    }

    int x = Integer.parseInt(br.readLine());

    Arrays.sort(arr);

    int left = 0;
    int right = n - 1;
    int answer = 0;

    while (left < right) {
      int sum = arr[left] + arr[right];
      
      if (sum > x) {
        right--;
      } else if (sum < x) {
        left++;
      } else {
        answer++;
        left++;
        right--;
      }
    }
    System.out.println(answer);
  }
  
}
