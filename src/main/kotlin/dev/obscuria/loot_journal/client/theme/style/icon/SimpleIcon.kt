package dev.obscuria.loot_journal.client.theme.style.icon

import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.effect.IconEffect
import dev.obscuria.loot_journal.client.theme.style.effect.NoneEffect
import dev.obscuria.loot_journal.client.theme.style.vars.Var
import dev.obscuria.loot_journal.client.theme.util.TupleCodec

data class SimpleIcon(
	val xOffset: Var<Int>,
	val yOffset: Var<Int>,
	override val paddingLeft: Var<Int>,
	override val paddingRight: Var<Int>,
	val effect: IconEffect
) : PickupIcon {

	override fun render(context: PickupContext) {
		effect.render(context)
		context.event.renderIcon(context)
	}

	override fun codec() = CODEC

	companion object {

		private val ZERO: Var<Int> = Var.DirectVar(0)
		private val ZERO_PAIR: List<Var<Int>> = listOf(ZERO, ZERO)

		val CODEC: MapCodec<SimpleIcon> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				TupleCodec(Var.INT, 2).optionalFieldOf("offset", ZERO_PAIR).forGetter { listOf(it.xOffset, it.yOffset) },
				TupleCodec(Var.INT, 2).optionalFieldOf("padding", ZERO_PAIR).forGetter { listOf(it.paddingLeft, it.paddingRight) },
				IconEffect.CODEC.optionalFieldOf("effect", NoneEffect).forGetter(SimpleIcon::effect)
			).apply(builder) { offset, padding, effect ->
				SimpleIcon(offset[0], offset[1], padding[0], padding[1], effect)
			}
		}

		val DEFAULT: SimpleIcon = SimpleIcon(ZERO, ZERO, ZERO, ZERO, NoneEffect)
	}
}
