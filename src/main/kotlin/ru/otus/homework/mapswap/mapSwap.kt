package ru.otus.homework.mapswap

/**
 * Меняет местами ключи и значения
 */
fun <K, V> Map<K, V>.swap(): Map<V, K> = entries.fold(emptyMap()) { acc, it ->
    return@fold acc + Pair(it.value, it.key)
}