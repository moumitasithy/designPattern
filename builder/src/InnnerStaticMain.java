





 class User {
    // সব ফিল্ড final, অর্থাৎ অবজেক্টটি Immutable
    private final String firstName; // Required
    private final String lastName;  // Required
    private final int age;          // Optional
    private final String phone;     // Optional

    // Private Constructor: শুধুমাত্র ইনার বিল্ডার ক্লাস এটি কল করতে পারবে
    private User(Builder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.age = builder.age;
        this.phone = builder.phone;
    }

    // Static Inner Class
    public static class Builder {
        private final String firstName;
        private final String lastName;
        private int age = 0;          // Default value
        private String phone = "";    // Default value

        // আবশ্যিক প্যারামিটারগুলো বিল্ডারের কনস্ট্রাক্টরে নেওয়া হয়
        public Builder(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        // ঐচ্ছিক প্যারামিটারের জন্য ফ্লুয়েন্ট মেথড
        public Builder age(int age) {
            this.age = age;
            return this; // নিজেকের রিটার্ন করছে চেইনিং-এর জন্য
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        // ফাইনাল অবজেক্ট রিটার্ন করার মেথড
        public User build() {
            return new User(this);
        }
    }
}



public class InnnerStaticMain {
    // ডিরেক্টর বা ইন্টারফেস ছাড়াই একদম ক্লিন কোডে অবজেক্ট তৈরি করা যায়
    User user = new User.Builder("Anik", "Ahmed")
            .age(23)
            .phone("017XXXXXXXX")
            .build();
}
