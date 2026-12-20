# Makefile курса mipt-pe-math-modelling
# Команды учебные, ничего не меняют в материалах курса.
# Агенту без вопроса разрешены только `make help` и `make progress` (см. opencode.json).

COURSE   := mipt-pe-math-modelling
DOSSIER  := progress/$(COURSE).md
TEMPLATE := progress/_template.md

# Файлы курса, наличие (и непустоту) которых проверяет `make check`.
# Папки course/models/t<i>_model_data/ в список не входят: их можно не хранить в репозитории.
REQUIRED := \
  AGENTS.md opencode.json CLAUDE.md README.md LICENSE Makefile .gitignore evals.md \
  .opencode/agents/$(COURSE).md \
  .agents/skills/breaking-down-assignments.md \
  .agents/skills/explaining-concepts.md \
  .agents/skills/checking-simulation-model.md \
  .agents/skills/checking-against-reference.md \
  .agents/skills/diagnosing-errors.md \
  .agents/skills/guiding-through-stages.md \
  .agents/skills/maintaining-course-progress.md \
  .agents/skills/estimating-orders-of-magnitude.md \
  .agents/skills/mesh-convergence-study.md \
  .agents/skills/preparing-oral-exam.md \
  .agents/skills/assessing-understanding.md \
  progress/_template.md \
  course/contract.json course/syllabus.md course/assignments.md \
  course/corpus/summary.md course/corpus/questions-review.md course/corpus/questions-exam.md \
  course/models/models-description.md course/models/models-description-short.md

.DEFAULT_GOAL := help
.PHONY: help init progress check

help:
	@echo "Курс $(COURSE). Команды:"
	@echo "  make help      эта справка"
	@echo "  make init      создать своё досье из шаблона (если его ещё нет)"
	@echo "  make progress  показать своё досье"
	@echo "  make check     проверить, что файлы курса на месте"

init:
	@if [ -f "$(DOSSIER)" ]; then echo "Досье уже есть: $(DOSSIER)"; else cp "$(TEMPLATE)" "$(DOSSIER)" && echo "Создано: $(DOSSIER)"; fi

progress:
	@if [ -f "$(DOSSIER)" ]; then cat "$(DOSSIER)"; else echo "Досье ещё нет. Создайте его командой: make init"; fi

check:
	@ok=0; miss=0; \
	for f in $(REQUIRED); do \
	  if [ -s "$$f" ]; then ok=$$((ok+1)); echo "  есть  $$f"; else miss=$$((miss+1)); echo "  НЕТ   $$f (нет файла или он пуст)"; fi; \
	done; \
	echo "Итого: есть $$ok, нет $$miss, всего $$((ok+miss))"; \
	[ $$miss -eq 0 ]
