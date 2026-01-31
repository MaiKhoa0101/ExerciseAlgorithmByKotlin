package com.example.giaithuat

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.giaithuat.ui.theme.GiaithuatTheme
import java.util.Vector
import kotlin.math.pow

var a : Vector<Int> = Vector<Int>()

class Solution {
    fun isPalindrome(x: Int): Boolean {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            println(false)
            return false
        }

        var original = x
        var reversedHalf = 0

        while (original > reversedHalf) {
            reversedHalf = reversedHalf * 10 + original % 10
            original /= 10
        }

        if (original == reversedHalf || original == reversedHalf / 10) {
            println("True")
            return true
        } else {
            println("False")
            return false
        }
    }


    fun threeSum(nums: IntArray): List<List<Int>> {
        nums.sort()
        var n = nums.size

        println("Sau khi sort " + nums.contentToString())
        var indexMoc: Int = -1
        var result = mutableListOf<List<Int>>()

        //Tim moc
        for (i in 1 until n) {
            if ((nums[i] > -1 && nums[i - 1] < 0) || (nums[i] == 0)) {
                indexMoc = i
                println(indexMoc)
                break
            }
        }
        if (indexMoc == -1) {
            println("Mang nay ko xai dc")
            return emptyList()
        }

        for (i in 0 until n) {
            for (j in i + 1 until n) {
                var batdau = 0
                var ketthuc = -1
                if (nums[i] + nums[j] < 0) {
                    if (j < indexMoc) {
                        batdau = indexMoc
                    } else {
                        batdau = j + 1
                    }
                    ketthuc = n - 1
                } else if (nums[i] + nums[j] > 0) {
                    batdau = j + 1
                    ketthuc = indexMoc - 1
                } else {
                    if (nums.sliceArray(j + 1 until n).contains(0)) {
                        var k = nums.sliceArray(j + 1 until n).find { it == 0 }
                        println("Chi so index cua k là " + k + j)
                        result.add(listOf(nums[i], nums[j], nums[k!! + j]))
                        break
                    }
                }

                var k = binarySearch(nums, -nums[i] - nums[j], batdau, ketthuc)
                if (k != -1) {
                    result.add(listOf(nums[i], nums[j], nums[k]))
                }
            }
        }
        result = result.distinct().toMutableList()
        println(result)
        return result
    }

    fun binarySearch(nums: IntArray, target: Int, start: Int, end: Int): Int {
        if (start > end) {
            return -1
        }
        var mid = (start + end) / 2
        if (nums[mid] == target) {
            return mid
        } else if (nums[mid] < target) {
            return binarySearch(nums, target, mid + 1, end)
        } else {
            return binarySearch(nums, target, start, mid - 1)
        }
    }

    fun lengthOfLongestSubstring(s: String): Int {
        var n = s.length
        var start = 0
        var end = 1
        var arr = mutableListOf<Char>()
        if (n == 0) {
            println(0)
            return 0
        }
        arr.add(s[0])
        var max = 1
        while (end < n) {
            println("arr = " + arr)
            if (arr.contains(s[end])) {
                var tempIndex = s.indexOf(s[end], start) - start
                for (i in 0..tempIndex) {
                    arr.remove(s[start])
                    start++
                }
            }
            arr.add(s[end])
            max = maxOf(max, arr.size)
            end++
        }
        println(arr)
        println(max)
        return max
    }

    fun findMedianSortedArrays(nums1: IntArray, nums2: IntArray): Double {
        fun merge(nums1: IntArray, nums2: IntArray): IntArray {
            var size1 = nums1.size
            var size2 = nums2.size
            var newnums = IntArray(size1 + size2)
            var i = 0
            var j = 0
            var index = 0
            while (i < size1 && j < size2) {
                if (nums1[i] < nums2[j]) {
                    newnums[index] = nums1[i]
                    i++
                } else {
                    newnums[index] = nums2[j]
                    j++
                }
                index++
            }
            if (i == size1) {
                while (j < size2) {
                    newnums[index] = nums2[j]
                    index++
                    j++
                }
            } else if (j == size2) {
                while (i < size1) {
                    newnums[index] = nums1[i]
                    index++
                    i++
                }
            }
            return newnums
        }

        var newnums = merge(nums1, nums2)
        var newsize = newnums.size
        var medianIndex: Int = (newsize / 2).toInt()
        if (newsize % 2 != 0) {
            return newnums[medianIndex].toDouble()
        }
        return (newnums[medianIndex] + newnums[medianIndex - 1]).toDouble() / 2
    }

//    fun longestPalindrome(s: String): String {
//        var arrResult = mutableListOf<String>("")
//        var n = s.length
//
//        if (n==0){
//            return ""
//        }
//        else if ( n == 1){
//            return s
//        }
//        else if (n == 2) {
//            if (s[0] == s[1]){
//                arrResult.add(s)
//                var maxString = arrResult.maxBy { it.length }.toString()
//                return maxString
//            }
//            else{
//                return s[0].toString()
//            }
//        }
//        var index = 0
//        while (index < n-1 && arrResult[0].length != n ){
//            var left = index
//            var right = index
//            while (left>= 0 && right < n){
//                if (s[left] == s[right] && left == index ){
//                    if (s.substring(left, right+1).length > arrResult[0].length){
//                        arrResult.clear()
//                        arrResult.add(s.substring(left, right+1))
//                    }
//                    right ++
//                }
//                else if (left == index && left >0) {
//                    if (s.substring(left, right).length > arrResult[0].length){
//                        arrResult.clear()
//                        arrResult.add(s.substring(left, right))
//                    }
//                    left --
//                }
//                else if (s[left] == s[right] && left != index && left > 0 && right < n-1){
//                    if (s.substring(left, right+1).length > arrResult[0].length){
//                        arrResult.clear()
//                        arrResult.add(s.substring(left, right+1))
//                    }
//                    left--
//                    right ++
//                }
//                else if (s[left] != s[right] && left<right && left != index){
//
//                    if (s.substring(left+1, right).length > arrResult[0].length){
//                        arrResult.clear()
//                        arrResult.add(s.substring(left+1, right))
//                    }
//                    break
//                }
//                else if (s[left] == s[right] && left<right){
//
//                    if (s.substring(left, right+1).length > arrResult[0].length){
//                        arrResult.clear()
//                        arrResult.add(s.substring(left, right+1))
//                    }
//                    break
//                }
//                else{
//
//                    if (s.substring(left, right).length > arrResult[0].length){
//                        arrResult.clear()
//                        arrResult.add(s.substring(left, right))
//                    }
//                    break
//                }
//            }
//            index ++
//
//        }
//        var maxString = arrResult.maxBy { it.length }.toString()
//        return maxString
//    }


    fun longestPalindrome(s: String): String {
        var dpArrayTwoDimension = Array(s.length) { BooleanArray(s.length) { false } }
        var n = s.length
        println(n)
        var maxStringResult = ""
        var lengthMaxString = 0


        if (n == 0) {
            println("KO co j")
            return ""
        } else if (n == 1) {
            println("Chi co 1 ky tu")
            return s
        } else if (n == 2) {
            println("Chi co 2 ky tu")
            if (s[0] == s[1]) {
                maxStringResult = s
            } else {
                maxStringResult = s[0].toString()
            }
            return maxStringResult
        }


        for (i in 0 until n) {
            for (j in i until n) {
                if (i == j || s[i] == s[j]) {
                    dpArrayTwoDimension[i][j] = true
                }
                if (dpArrayTwoDimension[i][j]) {
                    println("i la: " + i.toString() + " j la: " + j.toString())
                    println(s.substring(i, j + 1))
                    println(lengthMaxString.toString() + " va " + (j - i))
                    if (j - i > lengthMaxString) {
                        maxStringResult = s.substring(i, j + 1)
                        println("maxStringResult la: " + maxStringResult)
                        lengthMaxString = j - i
                    }
                }
            }
        }

        for (i in 0 until n) {
            for (j in 0 until n) {
                print(dpArrayTwoDimension[i][j].toString() + j.toString() + " ")
            }
            println()
        }

        println(maxStringResult)
        return maxStringResult
    }

    fun twoSum(nums: IntArray, target: Int): IntArray {

        var hashMap = mutableMapOf<Int, Int>()
        var left = 0
        var right = nums.size - 1
        var isContainsKey = false
        var j = 0
        while (left <= right) {
            isContainsKey = hashMap.containsKey(target - nums[left])
            if (isContainsKey) {
                j = hashMap[target - nums[left]]!!
                if (j != left) {
                    return intArrayOf(left, j)
                }
            }
            hashMap[nums[left]] = left

            isContainsKey = hashMap.containsKey(target - nums[right])
            if (isContainsKey) {
                j = hashMap[target - nums[right]]!!
                if (j != right) {
                    return intArrayOf(right, j)
                }
            }
            hashMap[nums[right]] = right

            left++
            right--
        }
        return intArrayOf()
    }

    fun findSubstring(s: String, words: Array<String>): List<Int> {
        var n = s.length - 1
        if (s.isEmpty() || words.isEmpty()) {
            return emptyList()
        }
        var lengthWord = words[0].length
        var hashMap = mutableMapOf<String, Array<Int>?>()
        var totalLen = lengthWord * words.size

        for (i in 0..s.length - lengthWord) {
            if (lengthWord + i <= n && hashMap.containsKey(s.substring(i, i + lengthWord))) {
                hashMap[s.substring(i, i + lengthWord)] =
                    hashMap[s.substring(i, i + lengthWord)]!!.plus(i)
            }

        }

        // B3: Tìm tổ hợp vị trí liên tiếp tạo chuỗi gồm tất cả từ
        var result = mutableListOf<Int>()
        val wordCount = words.groupingBy { it }.eachCount()

        for (i in 0..(s.length - totalLen)) {
            val seen = mutableMapOf<String, Int>()
            var j = 0
            while (j < words.size) {
                val word = s.substring(i + j * lengthWord, i + (j + 1) * lengthWord)
                if (!wordCount.containsKey(word)) break
                seen[word] = seen.getOrDefault(word, 0) + 1
                if (seen[word]!! > wordCount[word]!!) break
                j++
            }
            if (j == words.size) {
                result.add(i)
            }
        }

        return result
    }

    fun search(nums: IntArray, target: Int): Int {
        val n = nums.size
        if (n == 0) {
            return -1
        } else if (n == 1) {
            if (nums[0] == target) {
                return 0
            }
            return -1
        }

        var index = 0
        if (nums[0] <= target) {
            if (nums[0] == target) {
                return 0
            }
            index = 0
            while (index < n - 1 && nums[index] <= target) {
                if (nums[index] == target) {
                    return index
                } else {
                    if (target < nums[index] || nums[index] > nums[index + 1]) {
                        return -1
                    } else {
                        index++
                    }
                }
            }
        }
        if (nums[n - 1] >= target) {
            if (nums[n - 1] == target) {
                return n - 1
            }
            index = n - 1
            while (index > 0 && nums[index] >= target) {
                if (nums[index] == target) {
                    return index
                } else {
                    if (target > nums[index] || nums[index] < nums[index - 1]) {
                        return -1
                    } else {
                        index--
                    }
                }
            }
        }
        return -1
    }


    fun isMatch(s: String, p: String): Boolean {
        val m =s.length
        val n= p.length
        var dp = Array(m+1){BooleanArray(n+1) }
        dp[0][0] = true

        for ( i in 1..n){
            if (p[i-1]== '*'){
                dp[0][i]= dp[0][i-2]
            }
        }

        for (i in 1..m){
            for (j in 1 .. n){
                if (p[j - 1] == '*') {
                    dp[i][j] = dp[i][j - 2] ||
                            (dp[i - 1][j] && (s[i - 1] == p[j - 2] || p[j - 2] == '.'))
                } else {
                    dp[i][j] = dp[i - 1][j - 1] && (s[i - 1] == p[j - 1] || p[j - 1] == '.')
                }
            }
        }

        return dp[m][n]
    }


    fun divide(dividend: Int, divisor: Int): Int {
        var thuong = 0.toLong()
        var kq = 0.toLong()
        var isNegative = false
        var newDividend = dividend.toLong()
        var newDivisor = divisor.toLong()

        if (dividend <= Int.MIN_VALUE && divisor == -1) {
            return Int.MAX_VALUE.toInt()
        }

        if (dividend < 0) {
            if (newDividend <= Int.MIN_VALUE.toLong()) {
                newDividend = Int.MIN_VALUE.toLong()+1
            }
            if (newDividend >= Int.MAX_VALUE.toLong()) {
                newDividend = Int.MAX_VALUE.toLong()-1
            }
            newDividend = -newDividend
            isNegative = !isNegative
        }

        if (divisor < 0) {
            newDivisor = -newDivisor
            isNegative = !isNegative
        }

        var flagdone=false

        for (i in 1..newDividend) {
            for ( j in 1.. i) {
                kq = kq shl 1
                thuong +=1
                if (kq > newDividend) {
                    thuong -=1
                    break
                }
                if (kq == newDividend) {
                    flagdone =true
                    break
                }
            }
            if (flagdone){
                break
            }
        }

        if (isNegative){
            return -thuong.toInt()
        }
        return thuong.toInt()
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var solution = Solution()
//            solution.isPalindrome(92329)
//            solution.threeSum(intArrayOf(-1,0,1,2,-1,-4))
//            solution.lengthOfLongestSubstring("uqinntq")
//            solution.findMedianSortedArrays(intArrayOf(1,2), intArrayOf(3,4))
//            solution.longestPalindrome("aacabdkacaa")
//            solution.twoSum(intArrayOf(3,3), 6)
//              solution.findSubstring("barfoothefoobarman", arrayOf("foo","bar"))
//            solution.search(intArrayOf(1,3), 3)
//            println(solution.isMatch("aab", "a**.*"))
            println(solution.divide(-2147483648, -1))

        }
    }
}
