class KthLargest {
    private int kInt;
    private List<Integer> numsList;
    private int kthLargest;

    public KthLargest(int k, int[] nums) {
        this.kInt = k;
        this.numsList = Arrays.stream(nums)
                        .boxed()
                        .collect(Collectors.toCollection(ArrayList::new));
        Collections.sort(numsList);
    }
    
    public int add(int val) {
        numsList.add(val);
        Collections.sort(numsList);
        return numsList.get(numsList.size() - kInt);
    }
}
