import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class App {

    // W odpowiedzi na zainteresowanie naszą ofertą pracy chcielibyśmy zaprosić do
    // pierwszego etapu rekrutacji na stanowisko Junior Java Developer w firmie
    // Horus.
    // Poniżej przekazujemy zadanie z prośbą o analizę poniższego kodu i samodzielne
    // zaimplementowanie metod findFolderByName, findFolderBySize, count w klasie
    // FileCabinet- najchętniej unikając powielania kodu i umieszczając całą logikę
    // w klasie FileCabinet. Z uwzględnieniem w analizie i implementacji interfejsu
    // MultiFolder!

    interface Cabinet {
        // zwraca dowolny element o podanej nazwie
        Optional<Folder> findFolderByName(String name);

        // zwraca wszystkie foldery podanego rozmiaru SMALL/MEDIUM/LARGE
        List<Folder> findFoldersBySize(String size);

        // zwraca liczbę wszystkich obiektów tworzących strukturę
        int count();
    }

    public class FileCabinet implements Cabinet {
        private List<Folder> folders;

        private Stream<Folder> internalSearch(final List<Folder> folderList, final Function<Folder, String> getter,
                final String pattern) {
            return folderList
                    .stream()
                    .filter(f -> getter.apply(f).equals(pattern));
        }

        private List<Folder> extractFolders(List<Folder> source) {
            List<Folder> result = new ArrayList<Folder>(source);
            for (Folder f : source) {
                if (f instanceof MultiFolder) {
                    result.addAll(extractFolders(((MultiFolder) f).getFolders()));
                }
            }
            return result;
        }

        @Override
        public Optional<App.Folder> findFolderByName(String name) {
            return internalSearch(extractFolders(folders), Folder::getName, name).findFirst();

        }

        @Override
        public List<App.Folder> findFoldersBySize(String size) {
            return internalSearch(extractFolders(folders), Folder::getSize, size)
                    .collect(Collectors.toList());
        }

        @Override
        public int count() {
            return extractFolders(folders).size();
        }
    }

    interface Folder {
        String getName();

        String getSize();
    }

    interface MultiFolder extends Folder {
        List<Folder> getFolders();
    }

}