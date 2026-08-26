class Solution {
    public int maximumLengthSubstring(String s) {
        int [] freq = new int[26];

        int l = 0;
        int maxl = 0;
        for(int i=0; i< s.length(); i++){
            freq[s.charAt(i) - 'a']++;

            while(freq[s.charAt(i) -'a'] > 2){
                freq[s.charAt(l) -'a']--;
                l++;
            }
            maxl = Math.max(maxl ,i-l +1);
        }
        return maxl;
    }
}




// PS C:\Users\NITINSIR\Desktop\dsa-journey> git status
// On branch main
// Your branch is up to date with 'origin/main'.

// Changes to be committed:
//   (use "git restore --staged <file>..." to unstage)
//         modified:   Math/Medium/Smallest_Divisible_Digit_Product.java

// Untracked files:
//   (use "git add <file>..." to include in what will be committed)
//         String/

// PS C:\Users\NITINSIR\Desktop\dsa-journey> git add .
// PS C:\Users\NITINSIR\Desktop\dsa-journey> git commit -m "added new work"
// [main 2589f36] added new work
//  2 files changed, 25 insertions(+)
//  create mode 100644 String/Easy/Maximum_Length_Substring_With_Two_Occurrences.java
// PS C:\Users\NITINSIR\Desktop\dsa-journey> git push
// Enumerating objects: 11, done.
// Counting objects: 100% (11/11), done.
// Delta compression using up to 4 threads
// Compressing objects: 100% (5/5), done.
// Writing objects: 100% (7/7), 810 bytes | 810.00 KiB/s, done.
// Total 7 (delta 0), reused 0 (delta 0), pack-reused 0 (from 0)
// To https://github.com/Silki-Ghoshikar/dsa-mystery.git
//    712dd9b..2589f36  main -> main
// PS C:\Users\NITINSIR\Desktop\dsa-journey> 