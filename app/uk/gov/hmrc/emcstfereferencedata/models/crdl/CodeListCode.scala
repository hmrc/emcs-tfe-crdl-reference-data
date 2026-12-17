/*
 * Copyright 2025 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.emcstfereferencedata.models.crdl

import play.api.libs.json.{Format, JsonValidationError, Reads, Writes}
import uk.gov.hmrc.emcstfereferencedata.models.crdl.DomainPhase.*

case class CodeListCode(domainPhase: DomainPhase, value: String)

object CodeListCode {
  val BC08     = CodeListCode(Excise42, "BC08")
  val BC11     = CodeListCode(Excise42, "BC11")
  val BC17     = CodeListCode(Excise42, "BC17")
  val BC35     = CodeListCode(Excise42, "BC35")
  val BC36     = CodeListCode(Excise42, "BC36")
  val BC37     = CodeListCode(Excise42, "BC37")
  val BC41     = CodeListCode(Excise42, "BC41")
  val BC66     = CodeListCode(Excise42, "BC66")
  val BC106    = CodeListCode(Excise42, "BC106")
  val E200     = CodeListCode(Excise42, "E200")
  val HMRCBC36 = CodeListCode(VPD2026, "HMRCBC36")
  val HMRCBC37 = CodeListCode(VPD2026, "HMRCBC37")
  val HMRCBC66 = CodeListCode(VPD2026, "HMRCBC66")
  val HMRCE200 = CodeListCode(VPD2026, "HMRCE200")

  private val codes: Map[String, CodeListCode] = Set(
    BC08,
    BC11,
    BC17,
    BC35,
    BC36,
    BC37,
    BC41,
    BC66,
    BC106,
    E200,
    HMRCBC36,
    HMRCBC37,
    HMRCBC66,
    HMRCE200
  ).map(code => code.value -> code).toMap

  val writes: Writes[CodeListCode] = Writes.of[String].contramap(_.value)

  val reads: Reads[CodeListCode] = Reads
    .of[String]
    .filter(JsonValidationError("Unknown codelist code"))(codes.contains)
    .map(codes.apply)

  given Format[CodeListCode] = Format(reads, writes)
}
