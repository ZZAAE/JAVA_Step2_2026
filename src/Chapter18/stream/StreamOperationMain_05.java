package Chapter18.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamOperationMain_05 {

	public static void main(String[] args) {
		Student[] stuArr = { new Student(1, "홍길동", 85), new Student(2, "이범석", 77), new Student(3, "김홍석", 84),
				new Student(4, "최민호", 56), new Student(5, "김수정", 66), new Student(6, "최혜진", 79) };
		
		//학생 이름만 추출 후 리스트에 저장
		List<String> names = Stream.of(stuArr) //스트림 변환
				.map(Student::getName) //이름만 추출
				.collect(Collectors.toList()); 
		System.out.println(names);
		
		//영어 점수만 가져오기
		List<Integer> scores = Stream.of(stuArr) //스트림 변환
				.map(Student::getEng)
				.collect(Collectors.toList()); 
		System.out.println(scores);
		
		//영어 점수가 70점 이상인 학생의 이름만 가져오기
		List<String> scores70 = Stream.of(stuArr) //스트림 변환
				.filter(s -> s.getEng() >= 70)
				.map(Student::getName)
				.collect(Collectors.toList()); 
		System.out.println(scores70);
		
	}

}
