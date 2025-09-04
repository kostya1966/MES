package forms;
import elements.Formr;
import elements.Gridr;
import prg.A;
import prg.P;
import prg.V;

public class s_query extends Formr {
    private final String AL1="s_query";
    public s_query() {
        super("s_query","Список web запросов ",1000,500);
    }

    @Override
    public void LOAD_OBJ() { //вызывается из конструктора
        //P.WRITE_INFO("Сообщение в инфопанели");
        B[32] = P.addobjB(this, "B32", "Выбрать текущее значение", "Занести значение текущей записи в поле ввода"); //добавляем кнопку выбора текущей записи и закрытия формы
        B[32].setVisible(SPR); // если не справочник-выбора занчит не из поля ввода , значит невидимая
        B[0] =P.addobjB(this, "B0", "ЛОГИРОВАНИЕ", "Изменение текущего признака логирования на противоположный");
        B[1] =P.addobjB(this, "B1", "Кнопка 2", "Описание работы кнопки 2");
        G[0] =P.addobjG(this,AL1,1,1,880, 500);
        //B[0].setVisible(false); // при создании кода программно
        B[1].setVisible(false); // при создании кода программно
    }

    @Override
    public  void TABLEPROP(Gridr GRID) {//Свойства грида выполняется в P.addobjG
        GRID.VIEWRECNO=0; //не показывать номер записи в первой колонке -0
        GRID.RESTORECOL=1;//не восстанавливать размеры -0
        GRID.ALIAS = GRID.getName();     //когда ИМЯ ГРИДА И АЛИАС СОВПАДАЮТ
        GRID.FREAD="s_query_K";//форма корректуры по умолчанию пустая
//   GRID.TABLE="Gpartner..s_proper" ; // обращение к таблице при update insert delete по умолчанию равно GRID.ALIAS
        GRID.ENABLE_DEPLOY = false;  //вызов другой формы спецификации false - по умолчанию
        GRID.QUERY_MESS=true;  //сообщение при загрузке данных (true - есть по умолчанию)
        GRID.ENABLE_REFRESH=false;  //кнопка автообновления данных (false-запрещена по умолчанию)
        GRID.QUERYONLOAD=false;    //перегружать данные при запуске формы , даже если алиас существует false - по умолчанию
    }
    @Override
    public  void PREV_INITCOLUMN(Gridr GRID) {//Формирование массива для таблицы шапки и колонок , если несколько то по имени таблицы
        V.CAPTION= new String[]{"Ид.записи","Топик в запросе","Код в запросе code","Метод запроса","Приложение","Адрес клиента","Описание","Время последнего использования","Признак авторизации","Признак логирования","Счетчик использования","Пример запроса","Время ввода","ПК ввода"};
        V.FIELD= new String[]{"id_query","topic","code","method","app","iprem","descr","time_last","author","log","count_run","example","date_s","pc_s"};
        V.FSIZE= new int[]{48,78,63,63,105,103,497,133,70,69,76,527,100,100};
    }

    @Override
    public  String PREV_QUERY(Gridr GRID) {//Формирование строки запроса
        V.SELE="SELECT *  FROM s_query ORDER BY time_last desc";
        return V.SELE;
    }

    @Override
    public String PREV_QUERY_REC(Gridr GRID) {// для таблиц получение запроса для одиночной записи
        V.SELE = "SELECT *  FROM s_query WHERE id_query=" +A.GETVALSQL(AL1+".id_query");// для вызова при редактировании
        return V.SELE;
    }

    @Override
    public void LOC_ABOUT() {//Расположение объектов относительно друг друга
        if (G[0].SCROLL!=null) {
            G[0].SCROLL.setBounds(1, 1, this.getWidth()-20, this.getHeight()-80);
        }
        locate(B[0],null,V.LOC_LEFT,0,G[0].SCROLL,V.LOC_DOWN,0) ;
        locate(B[1],B[0],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;
        locate(B[32],B[1],V.LOC_RIGHT,0,G[0].SCROLL,V.LOC_DOWN,0) ;
    }

    @Override
    public void OPEN(){
        G[0].SETFOCUS();
    }

    @Override
    public boolean ISEDIT(Gridr GRID, int col) {//Разрешение на корректуру колонки
        if (GRID.FIELD[col-1].contains("BIT_")   ) {
            return false;
        }
        return super.ISEDIT(GRID, col); //по умолчанию запроещено false
    }
    @Override
    public void CHANGERECNO(Gridr GRID,int row,int rec)   {//выполняется при изменении записи в гриде
    }

    @Override
    public void CLICK_ALL(String name) {//нажатие мышки на объекты формы
        if ("B0".equals(name)) {//Для кнопки BO
            V.SELE = "" ;
            V.SELE=V.SELE+"UPDATE s_query SET log=case when log=0 then 1 else 0 end WHERE id_query="+A.GETVALSQL(AL1+".id_query")+ ";\n";
            if (P.SQLEXECUT(V.SELE)!=true){ return ;}
            QUERY_REC(G[0]);
            G[0].SETFOCUS();

        }
        if ("B32".equals(name)) {//Для кнопки B32 при вызове как справочник для выбора значений
            V.PARAMOT = new String[]{"OK"};
            THISFORM.DESTROY();
        }
    }


    @Override
    public void DEPLOY(String name) {
        String NAMEF="s_query";
        P.CLOSEFORM(NAMEF);
        A.CLOSE(NAMEF);
        Formr form=P.DOFORM(NAMEF);
        form.PARENTFORM=this;
    }    // для дочерних объектов на РАЗВЕРНУТЬ ИЗ ТУЛБАРА ДЛЯ ГРИДА




}//окнчание класса
