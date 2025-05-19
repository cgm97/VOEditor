
  

# VO Editor

  

**VO Editor**는 Java 개발자들이 Value Object(VO) 클래스를 쉽고 빠르게 생성할 수 있도록 돕는 **Eclipse Plug-in**입니다.

  

---

  

## 📌 프로젝트 개요

  

Eclipse 환경에 최적화된 VO 클래스 자동 생성기입니다.

Getter, Setter, toString 메서드까지 자동으로 생성해줍니다.

반복적인 코딩 작업을 줄이고, 일관된 클래스 생성을 지원합니다.

  

---

  

## 🧩 주요 기능

  

- Meta 정보 기반 VO 클래스 자동 생성

- Eclipse 내 메뉴와 연동된 직관적인 UI

- 템플릿 기반 코드 생성 (Getter / Setter / toString)

- 기존 클래스에서 VO 형태로 자동 변환

- Database Meta 정보 가져오기 지원

- VO 클래스 Meta 정보 Excel Export 지원

  

---

  

## 🛠️ 사용 방법

  

1. Eclipse에서 Java 프로젝트 내 VO 클래스를 선택

2. 우클릭 → `Open With` → **VO Editor** 클릭

3. 에디터에서 VO Meta 정의

4.  `VO File Generate` 클릭

5. 자동 코드 생성 완료 🎉

  

---

  

## 💡 플러그인

  

### 🔹 유저 정보 VO 클래스
```java
/**
 * 유저 정보 VO
 * @className	유저 정보
 * @date		2025. 05. 19.
 * @author		최규민
 * @history
 * ----------------------------------------------------------------------------
 * 변경일               작성자                 변경내용
 * ----------------------------------------------------------------------------
 * 2025. 05. 19.       최규민                 최초작성
 * ----------------------------------------------------------------------------
 *
 */
public class UserVO extends RpmAbstractVo {

	@ColumnName("이름")
	@ColumnLength(10)
	private String name;

	@ColumnName("나이")
	@ColumnLength(3)
	@InitValue("0")
	private int age;

	/**
	* 이름 Getter Method
	*/
	public String getName() {
		this.name = super.getValue(0);
		return name;
	}

	/**
	* 이름 Setter Method
	*/
	public void setName(String name) {
		super.setValue(0, name);
		this.name = name;
	}

	/**
	* 나이 Getter Method
	*/
	public int getAge() {
		this.age = super.getValue(1);
		return age;
	}

	/**
	* 나이 Setter Method
	*/
	public void setAge(int age) {
		super.setValue(1, age);
		this.age = age;
	}

}
```
### 🔹 VO Editor 화면

  

![VO Editor 스크린샷](https://github.com/user-attachments/assets/103195dd-61e9-4f3c-8f42-4774e055372e)

  

---

  

## 🌳 참조 VO 구조

  

VO Editor는 참조 VO가 존재할 경우 **Tree 구조**로 시각화하여 표현합니다.

  

### 🔸 가족 정보 VO 클래스

```java
/**
 * 가족 정보 VO
 * @className	가족 정보
 * @date		2025. 05. 19.
 * @author		최규민
 * @history
 * ----------------------------------------------------------------------------
 * 변경일               작성자                 변경내용
 * ----------------------------------------------------------------------------
 * 2025. 05. 19.       최규민                 최초작성
 * ----------------------------------------------------------------------------
 *
 */
public class FamilyVO extends RpmAbstractVo {

	@ColumnName("이름")
	@ColumnLength(10)
	private String name;

	@ColumnName("나이")
	@ColumnLength(3)
	private int age;

	/**
	* 가족관계
	*/
	@ColumnName("관계")
	@ColumnLength(2)
	private String relation;

	/**
	* 이름 Getter Method
	*/
	public String getName() {
		this.name = super.getValue(0);
		return name;
	}

	/**
	* 이름 Setter Method
	*/
	public void setName(String name) {
		super.setValue(0, name);
		this.name = name;
	}

	/**
	* 나이 Getter Method
	*/
	public int getAge() {
		this.age = super.getValue(1);
		return age;
	}

	/**
	* 나이 Setter Method
	*/
	public void setAge(int age) {
		super.setValue(1, age);
		this.age = age;
	}

	/**
	* 관계 Getter Method
	*/
	public String getRelation() {
		this.relation = super.getValue(2);
		return relation;
	}

	/**
	* 관계 Setter Method
	*/
	public void setRelation(String relation) {
		super.setValue(2, relation);
		this.relation = relation;
	}

}
```
### 🔸 유저 정보 VO 안에 가족 정보 VO 참조
```java
/**
 * 유저 정보 VO
 * @className	유저 정보
 * @date		2025. 05. 19.
 * @author		최규민
 * @history
 * ----------------------------------------------------------------------------
 * 변경일               작성자                 변경내용
 * ----------------------------------------------------------------------------
 * 2025. 05. 19.       최규민                 최초작성
 * ----------------------------------------------------------------------------
 *
 */
public class UserVO extends RpmAbstractVo {

	@ColumnName("이름")
	@ColumnLength(10)
	private String name;

	@ColumnName("나이")
	@ColumnLength(3)
	@InitValue("0")
	private int age;

	@ColumnName("가족리스트")
	@ColumnLength(15)
	private List<FamilyVO> family;

	/**
	* 이름 Getter Method
	*/
	public String getName() {
		this.name = super.getValue(0);
		return name;
	}

	/**
	* 이름 Setter Method
	*/
	public void setName(String name) {
		super.setValue(0, name);
		this.name = name;
	}

	/**
	* 나이 Getter Method
	*/
	public int getAge() {
		this.age = super.getValue(1);
		return age;
	}

	/**
	* 나이 Setter Method
	*/
	public void setAge(int age) {
		super.setValue(1, age);
		this.age = age;
	}

	/**
	* 가족리스트 Getter Method
	*/
	public List<FamilyVO> getFamily() {
		this.family = super.getValue(2);
		return family;
	}

	/**
	* 가족리스트 Setter Method
	*/
	public void setFamily(List<FamilyVO> family) {
		super.setValue(2, family);
		this.family = family;
	}

}
```
![유저 VO 내 참조](https://github.com/user-attachments/assets/23d120d8-cb8b-4042-880e-3d486a4978ba)

  

---