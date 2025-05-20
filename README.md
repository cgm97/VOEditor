# VO Editor

**VO Editor**는 Java 개발자들이 Value Object(VO) 클래스를 쉽고 빠르게 생성할 수 있도록 돕는 **Eclipse Plug-in**입니다.

---

## 📌 프로젝트 개요

Eclipse 환경에 최적화된 VO 클래스 자동 생성기입니다.

- `Getter`, `Setter`, `toString` 메서드를 자동 생성
- 반복적인 코딩 작업 감소
- 일관된 코드 스타일 유지

---

## 🧩 주요 기능

- Meta 정보 기반 VO 클래스 자동 생성
- Eclipse 내 메뉴와 연동된 직관적인 UI
- 템플릿 기반 코드 생성 (`Getter` / `Setter` / `toString`)
- 기존 클래스에서 VO 형태로 자동 변환
- Database Meta 정보 가져오기 지원
- VO 클래스 Meta 정보 Excel Export 지원

---

## 🛠️ 사용 방법

1. Eclipse에서 Java 프로젝트 내 VO 클래스를 선택
2. 우클릭 → `Open With` → **VO Editor** 클릭
3. 에디터에서 VO Meta 정의
4. `VO File Generate` 클릭
5. 자동 코드 생성 완료 🎉  

---
VO-Extends : VO class extends 관련 Java modules  
---

## 💡 플러그인

### 🔹 유저 정보 VO 클래스 예시

```java
/**
 * 유저 정보 VO
 * @className 유저 정보
 * @date 2025. 05. 19.
 * @author 최규민
 */
public class UserVO extends RpmAbstractVo {

    @ColumnName("이름")
    @ColumnLength(10)
    private String name;

    @ColumnName("나이")
    @ColumnLength(3)
    @InitValue("0")
    private int age;

    public String getName() {
        this.name = super.getValue(0);
        return name;
    }

    public void setName(String name) {
        super.setValue(0, name);
        this.name = name;
    }

    public int getAge() {
        this.age = super.getValue(1);
        return age;
    }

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
public class FamilyVO extends RpmAbstractVo {

    @ColumnName("이름")
    @ColumnLength(10)
    private String name;

    @ColumnName("나이")
    @ColumnLength(3)
    private int age;

    @ColumnName("관계")
    @ColumnLength(2)
    private String relation;

    public String getName() {
        this.name = super.getValue(0);
        return name;
    }

    public void setName(String name) {
        super.setValue(0, name);
        this.name = name;
    }

    public int getAge() {
        this.age = super.getValue(1);
        return age;
    }

    public void setAge(int age) {
        super.setValue(1, age);
        this.age = age;
    }

    public String getRelation() {
        this.relation = super.getValue(2);
        return relation;
    }

    public void setRelation(String relation) {
        super.setValue(2, relation);
        this.relation = relation;
    }
}
```

### 🔸 유저 VO 안에 가족 VO 참조

```java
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

    public String getName() {
        this.name = super.getValue(0);
        return name;
    }

    public void setName(String name) {
        super.setValue(0, name);
        this.name = name;
    }

    public int getAge() {
        this.age = super.getValue(1);
        return age;
    }

    public void setAge(int age) {
        super.setValue(1, age);
        this.age = age;
    }

    public List<FamilyVO> getFamily() {
        this.family = super.getValue(2);
        return family;
    }

    public void setFamily(List<FamilyVO> family) {
        super.setValue(2, family);
        this.family = family;
    }
}
```

![유저 VO 내 참조](https://github.com/user-attachments/assets/23d120d8-cb8b-4042-880e-3d486a4978ba)

---

## 📥 META Import 기능

테이블명 또는 컬럼명을 통해 META 정보를 조회하여 VO 필드로 추가할 수 있습니다.  
camelCase로 자동 파싱되어 필드명에 적용되며, 저장 시 에디터에 반영됩니다.

### 조회 화면 예시
![Meta조회](https://github.com/user-attachments/assets/7998f5f4-fac8-44ae-978c-88fd2c8525af)

### 저장 반영 예시
![Meta저장시](https://github.com/user-attachments/assets/91106d84-b5fb-4a90-9ee5-b55fdc2a1753)

### 자동 파싱된 VO 필드 예시

```java
@ColumnName("그룹회사코드")
@ColumnLength(2)
@InitValue("01")
private String cmgrpCd;

@ColumnName("퇴직연금공통코드")
@ColumnLength(30)
@InitValue("0")
private String rtpenCmnCd;

@ColumnName("퇴직연금공통코드명")
@ColumnLength(500)
@InitValue("0")
private String rtpenCmnCdnm;

@ColumnName("퇴직연금공통코드영문명")
@ColumnLength(500)
private String rtpenCmnCdEnm;

@ColumnName("퇴직연금공통코드설명")
@ColumnLength(500)
private String rtpenCmnCdEpl;

@ColumnName("연동여부")
@ColumnLength(1)
@InitValue("N")
private String lnkYn;

@ColumnName("삭제여부")
@ColumnLength(1)
@InitValue("N")
private String dlYn;

@ColumnName("최초거래점번")
@ColumnLength(3)
@InitValue("000")
private String fstTrnsBrno;

@ColumnName("최초거래자ID")
@ColumnLength(16)
@InitValue("0000000000000000")
private String fstDelrId;

@ColumnName("최초거래일시")
@ColumnLength(17)
@InitValue("99991231000000000")
private String fstTrnsDtti;

@ColumnName("최종변경점번")
@ColumnLength(3)
@InitValue("000")
private String ltChBrno;

@ColumnName("최종변경자ID")
@ColumnLength(16)
@InitValue("0000000000000000")
private String ltChprId;

@ColumnName("최종변경일시")
@ColumnLength(17)
@InitValue("99991231000000000")
private String ltChDtti;
```
