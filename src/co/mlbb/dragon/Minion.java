package co.mlbb.dragon;


    class Minion implements MinionPrototype{
        private Integer id;
        private String color;
        private Integer damage;
        private Double hp;
        private  String type;
        private Double speed;
        private String weapon;

        Minion(Integer id, String color, Integer damage, Double hp, String type, Double speed, String weapon) {
            this.id = id;
            this.color = color;
            this.damage = damage;
            this.hp = hp;
            this.type = type;
            this.speed = speed;
            this.weapon = weapon;
        }


        @Override
        public String toString() {
            return "Minion{" +
                    "id=" + id +
                    ", color='" + color + '\'' +
                    ", damage=" + damage +
                    ", hp=" + hp +
                    ", type='" + type + '\'' +
                    ", speed=" + speed +
                    ", weapon='" + weapon + '\'' +
                    '}';
        }

        public void setId(Integer id) {
            this.id = id ;

        }


        @Override
        public MinionPrototype clone() {
            return new Minion(id, color, damage, hp, type, speed, weapon );
        }

        public void setcolor(String color) {
            this.color = color;
        }
    }

