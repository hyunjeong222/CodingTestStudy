# [Unrated] 알고리즘 수업 - 선택 정렬 6 - 23900 

[문제 링크](https://acmicpc.net/problem/23900) 

### 성능 요약

메모리: 246868 KB, 시간: 1211 ms, 언어: Java 8

### 분류

분류 없음

### 제출 일자

2026년 12월 29일 12:27:13

### 문제 설명

<p>오늘도 서준이는 선택 정렬&nbsp;수업 조교를 하고 있다.&nbsp;아빠가 수업한&nbsp;내용을 학생들이 잘 이해했는지 문제를 통해서 확인해보자.</p>

<p><em>N</em>개의 서로 다른 양의&nbsp;정수가 저장된&nbsp;배열 A가 있다. 선택 정렬로 배열 A를 오름차순 정렬할 경우 정렬 과정에서 배열 A가 배열 B와 같은 경우가 발생하는지 확인해 보자. 초기 상태 배열 A도 정렬 과정에서 발생 가능한 경우로 생각하자.</p>

<p><em>N</em>이 매우 커서 시간 초과를 고민하고 있는 우리 서준이를 도와주자.</p>

<p>크기가&nbsp;<em>N</em>인 배열에 대한&nbsp;선택 정렬&nbsp;의사 코드는&nbsp;다음과 같다.</p>

<pre>selection_sort(A[1..N]) { # A[1..N]을 오름차순 정렬한다.
    for last &lt;- N downto 2 {
&nbsp;       A[1..last]중 가장 큰 수 A[i]를 찾는다
&nbsp;       if (last != i) then A[last] &lt;-&gt; A[i]  # last와 i가 서로 다르면 A[last]와 A[i]를 교환
    }
}</pre>

### 입력 

 <p>첫째 줄에 배열 A, B의 크기&nbsp;<em>N</em>(5&nbsp;≤&nbsp;<em>N</em>&nbsp;≤ 500,000)이 주어진다.</p>

<p>다음&nbsp;줄에 서로 다른 배열 A의 원소 A<sub>1</sub>, A<sub>2</sub>, ..., A<sub>N</sub>이 주어진다.&nbsp;(1&nbsp;≤ A<sub>i</sub>&nbsp;≤ 10<sup>9</sup>)</p>

<p>다음&nbsp;줄에 서로 다른 배열 B의 원소 B<sub>1</sub>, B<sub>2</sub>, ..., B<sub>N</sub>이 주어진다.&nbsp;(1&nbsp;≤ B<sub>i</sub>&nbsp;≤ 10<sup>9</sup>)</p>

### 출력 

 <p>선택 정렬로 배열 A를 오름차순 정렬하는 과정에서&nbsp;배열 A가 배열 B와 같은 경우가 발생하면 1, 아니면 0을 출력한다.</p>

