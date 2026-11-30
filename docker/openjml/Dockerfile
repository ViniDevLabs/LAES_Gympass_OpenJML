FROM maven:3.9.9-eclipse-temurin-17-noble

ARG OPENJML_VERSION=21.0.29
ARG OPENJML_SHA256=4fd633e1f555399e47bad8bbbe5ee1f4ae682dab74511ae9e4d7f0a10eeb914b

RUN apt-get update \
    && apt-get install -y --no-install-recommends curl unzip \
    && rm -rf /var/lib/apt/lists/* \
    && curl -fL --retry 3 \
       "https://github.com/OpenJML/OpenJML/releases/download/${OPENJML_VERSION}/openjml-ubuntu-24.04-${OPENJML_VERSION}.zip" \
       -o /tmp/openjml.zip \
    && echo "${OPENJML_SHA256}  /tmp/openjml.zip" | sha256sum --check \
    && unzip -q /tmp/openjml.zip -d /opt/openjml \
    && rm /tmp/openjml.zip \
    && /opt/openjml/openjml --version

ENV PATH="/opt/openjml:${PATH}"
WORKDIR /workspace

COPY verificar.sh /usr/local/bin/verificar-jml
RUN sed -i 's/\r$//' /usr/local/bin/verificar-jml \
    && chmod +x /usr/local/bin/verificar-jml

ENTRYPOINT ["verificar-jml"]
