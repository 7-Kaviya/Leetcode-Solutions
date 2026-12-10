int compare(const void *a, const void *b) {
    return strcmp(*(const char **)a, *(const char **)b);
}
char* longestCommonPrefix(char** strs, int strsSize) {
    if(strsSize==0){
        return "";
    }
    qsort(strs,strsSize, sizeof(char*),compare);
    char *first=strs[0];
    char *last=strs[strsSize-1];
    int min=strlen(first)<strlen(last)?strlen(first):strlen(last);
    char *ans = (char *)malloc((min + 1) * sizeof(char));
    int i;
    for(i=0;i<min;i++){
        if(first[i]!=last[i]){
            break;
        }
        ans[i]=first[i];
    }
    ans[i] = '\0';
    return ans;
}