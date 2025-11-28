//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Rectangle rect = new Rectangle(4, 10); // теперь тут буде ошибка до тех пор, пока мы не впишем значение
    // НО МЫ ДОБАВИМ ВТОРОЙ КОНСТРУКТОР И ТЕПЕРЬ ОН РАБОТАЕТ КАК ПУСТОЙ.-
    // так как классс по базе имеет пустой конструктор, то мы создадим некую пустую копию, с неопределенными
    // переменными
    System.out.println(rect.info());
    System.out.println(rect.width);
    //rect.height = 1;
    //rect.width = 5;
    System.out.println(rect.info());
    System.out.println(rect.width);
    System.out.println(rect.perimeter());
    //а если мы не хотим ничего прописывать сами, давай сделаем свой конструктор, определеим* его.
}
