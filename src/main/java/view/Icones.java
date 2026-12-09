package view;

import javax.swing.ImageIcon;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * Ícones do menu lateral embutidos no código (PNG em Base64), para não depender
 * de pastas no classpath. Origem: Material Design Icons (Pictogrammers, Apache-2.0),
 * na cor dourada do menu: home-outline, beehive-outline, thermometer, bee,
 * arrow-right e arrow-left.
 */
public final class Icones {

    private static final Map<String, String> ICONES = new HashMap<>();

    static {
        ICONES.put("inicio", ""
                + "iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAAABmJLR0QA/wD/AP+gvaeTAAACS0lEQVRYhe1Wv2sTYRh+3i+HuWuk"
                + "gyBmaFIi6CJOmeLg4GYdxF8ZdOs/IFKiXjv0QJo7CTq4FbqpSzqIQtFBHIoYBwUXBymUJJchOmrTuwvxXodc4vVI0jM2VWie5Y7n"
                + "e7/nee778XLAGAcdNOxEZianZuguoChTzi0izd23AMyaZJvRZQCzbQJP5S1nlk5pzZEH4HohZjdbqwDOB5TeyLZziU5o30cWYGtz"
                + "6ZgkiTUG0h5V955xT+xjq+VeOHx84WtYTRG20CrfS0Ukse4z3ySKnMVPZMD4AgAMpCNSpGTX8if3NIBjGqchpLcAPGH+0GpKGTlx"
                + "e0NJqeWmiJ4B4Z03lmKX1hsVPT1Q1MOuW2CV9XMQeAZg0qNey4q4TEfv/PDXcb0Qs51WEYQZj2oQ4aqcUF8N0h+4AtumfgUCa11z"
                + "xhP525GZoDkAUDzXkJPORTBWPCrGjOeWaVwf5NF3BeyKcZOJH3ZCMuFRmPvOzGRXjUUQFn9TUCem1fuhAjAzOaZRYGDOx+aV5PzC"
                + "IOMgrGp+CaB5n9GDaOJujojYX7djC9oNxljZaQ4w06c/Me81h4E5u2o85s/aoZ4BuF6I2Wb0Rbe7jQKEG/Zk9CVvaJ0DDak7Fs81"
                + "gO4JxnZFv0aEYlDDquoc5PxQkmqPbUV2Ylpd7VUfuhGNClKImn6oEaGE9hdmAEwNIzL0ChChJCfUrJxQs50g+xpgrzAO8M8DhLoF"
                + "RChaVT2U4G59Ioj/eAUiwiR2e3YvAHCZ3/vfBfX/tWAhzL9KOcYYo8QvUYHWS0BZqYsAAAAASUVORK5CYII=");
        ICONES.put("colmeias", ""
                + "iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAAABmJLR0QA/wD/AP+gvaeTAAADoUlEQVRYhcWWP2wbZRiHn/dznLtz"
                + "qqqqVImQ2AYR1EwwtAMgpQtiCl0QRB2iUrUMHShigDSOQOoATigVElmLQKBQIdOFsjCgDCURHaIOTIWkKrHTZKIImvTOcXIvQ86O"
                + "E/t8rp2Id7q77/1+z+/7ey/8zyHNJHmLn7ziG/9VA93N5PuwYnx+tNOZn9syoPOTVtF6dE3R15oB14iLXLe8xLA8+04xLMc0EnCt"
                + "tSutwgFU9XW3c/XThibDGh6uZI90lGQZ6ABWVPUNJ9V3S2RoszE0F/MKCy+B5IAngFLJaPfB3rG/6uWHzkB8Q44FcFT1ciI9NhsF"
                + "BxAZ2nRSY78oWh55vNM3x8Pyw5fAZ6NKtanNGhaqmxthbaEGisa6DbhsrdOIm88OqOZi0bBczM1PnBBkJPjkFjG3w/LrjixYx9PA"
                + "FZDDUdAISw+A9+xk3zf1lrDGQACfAjnVHrhG+Ts72Te820TH7jRvaeFsFXwV5aYY1lpC+nQhnAAOgJzylhamgasNDYia84oCrErM"
                + "HLd7Lv7eCrwcxXvZfj8mc0CXqDm/20DNJlT0aPA02y4cwHp67A4wu1O7gQHgAQAi/To/abVrQO9dsoH+4LXmMqpZAoUfBN5GSXvW"
                + "2k9ufvxr1db2gAhdHpwBUoH2jZqcClhzMW9p4SNULgBdrQCbiDVg0k4+82H5NFRmwCvc/RLk9D6By9EFZLzC3R7gTcoz4OazAyA3"
                + "g6QVVb0Mcn9P0UKvwEjwgwKVASc9OtPB1lU/qBokqgwl0pmZKD2dv3TQc+LHAGyrY06OXHwY1cfNZ+cqAzX+IDBjAFS3Kx173fst"
                + "UqiQPeda9iK+mcY3066reTc/fjaqn10y29oq3WwfQ5mviFvWuUYi3uLESVSuCnqo/C14/sL7c2KwofG4vrX9Jn9Q2QPLEyk29A7g"
                + "BK23RCjUE1HlRaA3hLEkwq8h/ZLAC2UvGts8muj5oFA5hm5hYhjVr+rdDXscJUTOOMnRa1TfhE5ydAqY2mc4wLdlONUX0T+Fzw53"
                + "avE+YDeqAd38uO5WrA4nldnxi69TI7pFpedQOvM31TPQSfG5AP5YNWBU1KkRHcvwfLm9YkACeNCrrRow0pRK5SdXMbAei8/BViH6"
                + "ODVgVNSpEUvrxp+rmKlOfrSYnRSRC+1CGxoSPk8kM++W33fUA876gfdF5Pp+wUX43vm3OLLjW71Ed/Hjl9WYkwae3AuwD8uyyQ3n"
                + "qcz0XujtafwHxQ9sWu7o9F4AAAAASUVORK5CYII=");
        ICONES.put("temperatura", ""
                + "iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAAABmJLR0QA/wD/AP+gvaeTAAABu0lEQVRYhe2XPUscURSGnzO7ulds"
                + "tBTZAbGQoKkVhBA1IQEbU/gDrG1jmE0iLIiuBlOJtf2CtQk2tiGpYiVoZD96PwLurFn3pHCWBBG8dxxMQE91mLnv+z6cuczMhfte"
                + "Eld4dJjv6khnRlDR2kX4pbsvfxzHx4sjqpWXZkwqU1JlS9FPJpWphuXl2ThezhMISyvPVZqfr9GqiEyabLDl4uc+Aa+5EoVfAO9B"
                + "5qNeUF1wtUu7ClQZitrtDj+3CFArF0aBlwqPXf3i7IE2ABF+ti781bffBUCi9c8BnPdAq1TJnpUK063+zgGAERGKt9DD//AIHgAe"
                + "AJwAatXFsRvXVApPXTytv4ZnlaVhUdkBzA1LwyY86fRzX218rSagWkyJyoZFOIDxYEO1mEoMoF7dfwE8slkb1WC98uNZYgCoN+EQ"
                + "HmkYTwxA0R73fO1NDAD01BUAsdPYAQhWO/qK6FtiAGHjfBP98wdkUafml2wmBtDdlz8WT97ZpgvyVvqDk8QAAEw2WBP4aBG+avxg"
                + "3dbX6VVs/NzrJvoK2L16T+G7h0wZP5hz8Yx9NAvLH/qRxsBlenrP+G8O4nrd7/oNuDp9p+3ceNgAAAAASUVORK5CYII=");
        ICONES.put("abelha", ""
                + "iVBORw0KGgoAAAANSUhEUgAAAEAAAABACAYAAACqaXHeAAAABmJLR0QA/wD/AP+gvaeTAAAFcElEQVR4nO2aXWwUVRTHf2f6MbPb"
                + "IiJES2m3lAiaABKEEDQILxoximJMSYwm+mCwYuQBA+wCJpsYKKCiEjGCUQIJvsCDIYJBjZEEfRACIl/hK7AtVhRjDV87u+zO8aG0"
                + "Kd1p2c5MKQnze5t7z5zzv2fu7j1z70BISEhISEhISEhISMgdiAy0ADeuNq9YYIhMBbBqE3P6M1Zpfzr3iiEyVZWGWxLrVgS5nbnj"
                + "EzDg/wFXW1ZNEfLPozINqBIYqlABlAOISqN5YciXMvn1a/0Rf8ASkGlePs5B1oA8UYT5KVFjnlW3+PugdQSWAD251syYV2Y4ykQR"
                + "KkQ5R4n+ZNUsOdHd9mqqqUGETUCkDyHyCgujscSHQWkmiASoqmSaV81V0SRQ5WJySJUtlOa/io5Y1mKnVsxXkY+8xhaVRqsuvt6v"
                + "7k5/fm7Wk8m70qa5WeC5IswdgQMKD/uMazsOj1aMTBzw4aMTz6uAHkmW26a5vcjBAxgKk3obvEAb6C6EHUBrD2aWYbDcm2oXUV5v"
                + "tAeZi4EZAem4rErcvJSpisSWzIzUJp6xauM1KvoCcN7Ffmamefm4IAJ7mop6YdUgO+20AINdutMoOYRBfXBpg24XYZNZc/8ukTn5"
                + "TmetK2Pk9GegpjcHImz1UjZ7mgEZO/+Y6+CVLdalzN1WLD7YgSkKn4D+W4RLC2SOquywW04326mm1XaqaRRApDrejOjLXnQWg6cE"
                + "OOA2/dJZw5wvY5NZEdGKWGJvNJZ4y8pUVqtqgwrfALki3FersFBFflBVAYjULtktyH4X24sCbQJtqlzxMhZPL0OicpdL8+HBtQsK"
                + "nraMnp8BtgHbLp9ZXWWU5F8SeBX3JHZB6+1zTdOB3QCKHqd9BekkbzgzKmuW/uZlDB14mgGK/ufSPEI12WtCK+sXnY/GEh+oaqPC"
                + "7zcPZLwCcOnUe/cCT3fvLstLtm/KC/GUAANxE19tt1gbtGWNa3WXbl0Zs1NNc+3mpn0iskfgoZtH0gb9O1lZaubeBQpmXfZa2T9e"
                + "9HfF2yrQmozaOTMFDHPpPg8cEOS44pgiMkxhPMqDnmKh6wR5w+VhnYzEEmO8+OyK54osnWpKIKzwK8ArCp9GY4k3/frxXAhZ2Yo1"
                + "wBG/AjySMyhZE4QjzwmQ0fMzOLlZKMeDEEL7Uz1YpOXnVmzR6SBi+toRiox854yovB2EEAAcmVdEEvZa+eyCoEL63hJTg4nBSGFv"
                + "dGT8F0Pki56DsTOfc2ZJfdIOKGYAu8JKLJBtFWEDQIbyLeVkVreXx127Zb9VFy+oBfwSwKao9mVXp2cvRn4XQHs1qV8X9KMTLra+"
                + "77bs+sL/T0Bwqwr7ytHoiGUtHReirj+DkrJr2acCiHUDvhNgqBwOQMehrhdmLPMjcLa7kYgxO4BYN+B/BpTxbfsK5sMHekNJK5J0"
                + "ENnoYvek7ltf5idWd3wnoP19nZ3+RBiZgsacbnYxrcje1+appO45diBOJAF4fjNT0Qe6t0XqE2fdNlMcnHu8xnEjkASYtfFDorLI"
                + "swNlUve3yPZrqSywdYx8QZsPAjsbtOriH4uwyuPtVbZm13XsJ1w8t2KorZmNHcdjXdHSXMq32C4EfjRmNzc1KqwFvPxZ/Qn6B8jY"
                + "Hk6NDkdiifEByOwk8NNhK5b4zHCMCdf39vvKcJDJvRyZBXosRn8fjqZbV8Ykr8+qMlahWiCqgm04HEN4TWFI8d70V6s2+4hI0glS"
                + "44CdDqdTK6ch+l2RB6Qn8jlneuWopX8FrWPAPpCI1MX3GOJMBY72ZqdwUEvyj/fH4LkdPpDQI8nydKU12xBeVHSMwHAFG+GYKFvN"
                + "TMXG61vrISEhISEhISEhISEhIUHxP7j+zMx4hkn0AAAAAElFTkSuQmCC");
        ICONES.put("seta_direita", ""
                + "iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAAABmJLR0QA/wD/AP+gvaeTAAABJ0lEQVRYhe2WQUrDQBSGvzdqIxZy"
                + "ALXu9AaC3Qj1CuJZRBTqQlpE0HvUvSCIiMewu7aKO1cNQeyMm1m4aEp4M0aEfLsMZP5v3uQ9AjU1/5npqL87HV2uh+xhtC9mk17b"
                + "wIPBPmXji43KBcTSBVJgW9zSo7YSaoHVxsoh8Owfd7SVEK0AgHu/auafX3fAvl8aOpl11lpnr5UIxJAIFgiViCIQIhFNQCsxVyCb"
                + "9NrMZFMjIcalOLn2LQrwYjGd5tbxW2mBfNwfOMeRRqCAwkqo50AsluctWnE3WLnVbFh4Ba2T8legxQ3P0zxJ7oE9v6T7CKsKjyag"
                + "DY8iEBIeLBAaHiQQI5yiNixDnjQGP8IXttoi1IPIOjkV+PAnPygatb9KjJ/Smpo/5xvqqLZSu6b7JQAAAABJRU5ErkJggg==");
        ICONES.put("seta_esquerda", ""
                + "iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAAABmJLR0QA/wD/AP+gvaeTAAABNUlEQVRYhe2WMUvDQBiGn7sElFbE"
                + "TQhiQdDBVVy7FfwF/hAXsV26iOY/uDv4EwQLLp1cHRwcgghOQjCoRe8crAq2aO/LnUXIMwYu73PcvV8CFRX/mSJLkyI72CzzDi1d"
                + "+HC9v6gxpxp6j9lh808FiixNolifA+tAHUxbKhC7LvjYObAGgKU/OxhsSwWUa3gU67Phzofhz1tqtZsHFwgRPrFAqPCJBEKG/yoQ"
                + "OvxHgSJLE43pfd52yFF2xxolC4/sTW2p3f/+eGwNR6r2zjxWHSmn3nyhrDoBRgTEk9AXUz8Cp0uo4OLJ0lpo7N2LJMbgXEPfEqJB"
                + "5FNCPIp9SZT6GPmQcG61bwnnOTC30rkz6BZwBWBhY0bZY0m4SACgvrx7+/pimsAlkFsddaUCpfDxU1pRMXXeAOqQrSJhN3KqAAAA"
                + "AElFTkSuQmCC");
    }

    private Icones() {
    }

    public static ImageIcon get(String nome) {
        String base64 = ICONES.get(nome);
        if (base64 == null) {
            throw new IllegalArgumentException("Ícone inexistente: " + nome);
        }
        return new ImageIcon(Base64.getDecoder().decode(base64));
    }
}