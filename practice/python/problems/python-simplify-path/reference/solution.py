class Solution:
    def simplify_path(self, path: str) -> str:
        segments = path.split('/')
        directories = []
        for segment in segments:
            if segment == '..':
                if len(directories) > 0:
                    directories.pop()
            elif segment != '' and segment != '.':
                directories.append(segment)
        return '/' + '/'.join(directories)
