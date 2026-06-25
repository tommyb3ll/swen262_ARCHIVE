package design.database.sort;

import design.model.Comic;
import java.util.List;
import java.util.Comparator;
import java.util.Collections;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;

/**
 * Concrete sort strategy for the comics' series
 * 
 * Sorts the list of comics by their publication date
 */
public class DateSort implements SortStrategy{
    @Override
    public List<Comic> sort(List<Comic> comics)
    {
        Collections.sort(comics, new Comparator<Comic>() {
            DateFormat format1 = new SimpleDateFormat("MMM d, yyyy");
            DateFormat format2 = new SimpleDateFormat("MMM yyyy");
            Date date1;
            Date date2;
            @Override
            public int compare(Comic o1, Comic o2) {
                try {
                    date1 = format1.parse(o1.getPublicationDate());
                }
                catch (ParseException e) {
                    try {
                        
                        date1 = format2.parse(o1.getPublicationDate());
                    }
                catch (ParseException e2) {
                    throw new IllegalArgumentException(e2);
                }
            }
            try {
                    date2 = format1.parse(o2.getPublicationDate());
                }
                catch (ParseException e) {
                    try {
                        
                        date2 = format2.parse(o2.getPublicationDate());
                    }
                catch (ParseException e2) {
                    throw new IllegalArgumentException(e2);
                }
            }

            return date1.compareTo(date2);
            }
        });

        return comics;
    }
}
