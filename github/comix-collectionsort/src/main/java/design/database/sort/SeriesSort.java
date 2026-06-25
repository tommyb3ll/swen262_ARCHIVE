package design.database.sort;

import design.model.Comic;
import java.util.List;
import java.util.Comparator;

/**
 * Concrete sort strategy for the comics' series
 * 
 * Sorts alphabetically by series title, then by the colume number, and then by the issue number
 */
public class SeriesSort implements SortStrategy{
    
    @Override
    public List<Comic> sort(List<Comic> comics)
    {
        Comparator<Comic> seriesCmparator = Comparator
        .comparing(Comic::getSeriesTitle)
        .thenComparingInt(Comic::getVolumeNumber)
        .thenComparing(Comic::getIssueNumber);

        comics.sort(seriesCmparator);

        return comics;
    }
}
