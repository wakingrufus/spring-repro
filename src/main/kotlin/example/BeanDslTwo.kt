package example

import org.springframework.beans.factory.BeanRegistrarDsl

class BeanDslTwo : BeanRegistrarDsl({
    registerBean<BeanTwo>()
})