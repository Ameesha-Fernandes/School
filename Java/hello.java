class hello {
    public static void main(String[] args) {
        int x = 10;
        int y = x;
        y = 20;

        int[] arr1 = {1, 2, 3};
        int[] arr2 = arr1;
        arr2[0] = 99;
        System.out.println("values:" + arr1[0] + "and" + arr2[0]);
    }
}