# Диаграммы классов

## Singleton (Config)

\x60\x60\x60mermaid
classDiagram
    class Config {
        -static Config instance
        -Config()
        +static Config getInstance()
    }
    Config ..> Config : создаёт единственный экземпляр
\x60\x60\x60

## Strategy (ReportPrinter и ReportFormat)

\x60\x60\x60mermaid
classDiagram
    class ReportPrinter {
        -Map~String, ReportFormat~ formats
        +ReportPrinter()
        +String print(List~Station~ stations, String format)
    }
    class ReportFormat {
        <<interface>>
        +String format(List~Station~ stations)
    }
    class TextFormat {
        +String format(List~Station~ stations)
    }
    class CsvFormat {
        +String format(List~Station~ stations)
    }
    class HtmlFormat {
        +String format(List~Station~ stations)
    }
    class JsonFormat {
        +String format(List~Station~ stations)
    }
    ReportPrinter --> ReportFormat : использует
    ReportFormat <|.. TextFormat : реализует
    ReportFormat <|.. CsvFormat : реализует
    ReportFormat <|.. HtmlFormat : реализует
    ReportFormat <|.. JsonFormat : реализует
\x60\x60\x60
