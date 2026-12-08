#ifndef V8_SYMBOL_SYMBOL_WRAPPER_H
#define V8_SYMBOL_SYMBOL_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8SymbolV8SymbolNew(void* isolate, void* description);
void* v8SymbolV8SymbolFor(void* isolate, void* description);
void* v8SymbolV8SymbolForApi(void* isolate, void* description);
void* v8SymbolV8SymbolDescription(void* arg0This, void* isolate);
void* v8SymbolGetAsyncIteratorExternV8SymbolGetAsyncIterator(void* isolate);
void* v8SymbolGetHasInstanceExternV8SymbolGetHasInstance(void* isolate);
void* v8SymbolGetIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(void* isolate);
void* v8SymbolGetIteratorExternV8SymbolGetIterator(void* isolate);
void* v8SymbolGetMatchExternV8SymbolGetMatch(void* isolate);
void* v8SymbolGetReplaceExternV8SymbolGetReplace(void* isolate);
void* v8SymbolGetSearchExternV8SymbolGetSearch(void* isolate);
void* v8SymbolGetSplitExternV8SymbolGetSplit(void* isolate);
void* v8SymbolGetToPrimitiveExternV8SymbolGetToPrimitive(void* isolate);
void* v8SymbolGetToStringTagExternV8SymbolGetToStringTag(void* isolate);
void* v8SymbolGetUnscopablesExternV8SymbolGetUnscopables(void* isolate);

#ifdef __cplusplus
}
#endif

#endif /* V8_SYMBOL_SYMBOL_WRAPPER_H */
