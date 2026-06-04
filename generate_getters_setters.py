import os
import re

directories = [
    r"c:\project-pmwbjt\TransaksiElektronik-TongGO\src\main\java\com\example\TongGo\model",
    r"c:\project-pmwbjt\TransaksiElektronik-TongGO\src\main\java\com\example\TongGo\dto"
]

def capitalize(s):
    return s[0].upper() + s[1:] if s else ""

for directory in directories:
    for filename in os.listdir(directory):
        if filename.endswith(".java"):
            filepath = os.path.join(directory, filename)
            with open(filepath, "r", encoding="utf-8") as f:
                content = f.read()

            if "@Data" in content:
                print(f"Processing {filename}...")
                # Remove @Data
                content = re.sub(r"@Data\s*", "", content)
                content = re.sub(r"import lombok\.Data;\s*", "", content)

                # Extract fields to generate getters and setters
                # Pattern for fields: private Type name; or private Type name = value;
                field_pattern = re.compile(r"private\s+([\w<>,\s]+)\s+(\w+)(?:\s*=\s*[^;]+)?\s*;")
                fields = field_pattern.findall(content)

                getters_setters = "\n"
                for type_name, field_name in fields:
                    type_name = type_name.strip()
                    field_name = field_name.strip()
                    
                    # Getter
                    prefix = "is" if type_name.lower() == "boolean" else "get"
                    getters_setters += f"    public {type_name} {prefix}{capitalize(field_name)}() {{\n"
                    getters_setters += f"        return {field_name};\n"
                    getters_setters += f"    }}\n\n"
                    
                    # Setter
                    getters_setters += f"    public void set{capitalize(field_name)}({type_name} {field_name}) {{\n"
                    getters_setters += f"        this.{field_name} = {field_name};\n"
                    getters_setters += f"    }}\n\n"

                # If @AllArgsConstructor, we might need a constructor too
                if "@AllArgsConstructor" in content:
                    content = re.sub(r"@AllArgsConstructor\s*", "", content)
                    content = re.sub(r"import lombok\.AllArgsConstructor;\s*", "", content)
                    
                    class_name = filename.replace(".java", "")
                    constructor_args = ", ".join([f"{t.strip()} {n.strip()}" for t, n in fields])
                    constructor_body = "\n".join([f"        this.{n.strip()} = {n.strip()};" for t, n in fields])
                    
                    constructor = f"    public {class_name}({constructor_args}) {{\n{constructor_body}\n    }}\n\n"
                    getters_setters = constructor + getters_setters

                # If @NoArgsConstructor
                if "@NoArgsConstructor" in content:
                    content = re.sub(r"@NoArgsConstructor\s*", "", content)
                    content = re.sub(r"import lombok\.NoArgsConstructor;\s*", "", content)
                    
                    class_name = filename.replace(".java", "")
                    constructor = f"    public {class_name}() {{}}\n\n"
                    getters_setters = constructor + getters_setters

                # Insert before the last closing brace
                last_brace_idx = content.rfind("}")
                if last_brace_idx != -1:
                    content = content[:last_brace_idx] + getters_setters + content[last_brace_idx:]

                with open(filepath, "w", encoding="utf-8") as f:
                    f.write(content)
                print(f"Updated {filename}")
