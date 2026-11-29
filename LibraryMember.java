abstract class LibraryMember {
    int memberId;
    String memberName;
    String memberType;
    LibraryMember(int id, String name, String type) {
        memberId = id;
        memberName = name;
        memberType = type;
    }
    abstract int calculateBorrowLimit();
    void displayMember() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
        System.out.println("Member Type: " + memberType);
        System.out.println("Borrow Limit: " + calculateBorrowLimit());
    }
}