package example

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.context.annotation.Import

@SpringBootApplication
@Import(value = [BeanDslOne::class, BeanDslTwo::class])
open class MyApplication