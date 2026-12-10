class Solution {
    public int inversionCount(int arr[]) {
        // code here
        return mergeSort(arr, 0, arr.length - 1);
    }
    private int mergeSort(int[] a, int left, int right) {
        int count = 0;
        if (left < right) {
          int mid = left + (right - left) / 2;
          count += mergeSort(a, left, mid);
          count += mergeSort(a, mid + 1, right);
          count += merge(a, left, mid, right);
        }
        return count;
      }

      private int merge(int[] a, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;
        int inversions = 0;

        while (i <= mid && j <= right) {
          if (a[i] <= a[j]) {
            temp[k++] = a[i++];
          } else {
            temp[k++] = a[j++];
            inversions += (mid - i + 1);
          }
        }

        while (i <= mid) {
          temp[k++] = a[i++];
        }

        while (j <= right) {
          temp[k++] = a[j++];
        }

        for (int idx = 0; idx < temp.length; idx++) {
          a[left + idx] = temp[idx];
        }

        return inversions;
      }
}