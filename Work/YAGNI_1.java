// Создание многофункционального класса

public class YAGNI_1 {
    public class User {
        private String name;
        private String email;
        private String address;

        // Оставляем только данные и доступ к ним
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
    }
}

// Здесь я удалила дополнительные действия, которые могут либо измениться, либо они не нужны прямо сейчас. И оставила только данные и доступ к ник
