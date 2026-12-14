class Solution {
    public boolean isPalindrome(String s) {
        ArrayList<Character> arr2=new ArrayList<>();
        String small=s.toLowerCase();
        int index=0;
        for(int i=0;i<small.length();i++){
            char ch=small.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                arr2.add(ch);
                index++;
            }
            
        }
        Character[] arr=arr2.toArray(new Character[0]);
        char[] arr1=new char[arr.length];
        for(int a=0;a<arr.length;a++){
            arr1[a]=arr[a];
        }
        int left=0;
        int right=arr.length-1;
        while(left<right){
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;right--;
        }
        for(int k=0;k<arr1.length;k++){
            if(arr[k]==arr1[k]){
                continue;
            }else{
                return false;
            }
        }
        return true;
        
    }
}
