class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] arr1 = new int[256];
        int[] arr2 = new int[256];

        if(s.length() != t.length()) return false;

        for(int i=0; i<s.length(); i++){
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            if(arr1[c1] != arr2[c2]) return false; //check position
            arr1[c1] = i+1;
            arr2[c2] = i+1; 
        }
        return true;

        //BBBAAABA -> AAABBBBA [B->A, A->B, 7th B->B!, 8th A->A!] --- first 6 char has no problem to map B->A, A->B but when you come to 7th B the mapping become B instead of A so its not isomorphic. --- false

        //this case fails when freq count maps are used

            // int n1 = s.length();
            // int n2 = t.length();

            // int[] freq1 = new int[26];
            // int[] freq2 = new int[26];

            // for(int i=0; i<n1; i++){
            //     freq1[(s.charAt(i))-'a']++;
            // }
            // for(int i=0; i<n2; i++){
            //     freq2[(t.charAt(i))-'a']++;
            // }
            // Arrays.sort(freq1);
            // Arrays.sort(freq2);

            // for(int i=0; i<26; i++){
            //     if(freq1[i] != freq2[i]) return false;
            // }
            // return true;
    }
}