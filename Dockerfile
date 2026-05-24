# Copyright 2020 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#      http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# FROM openjdk
FROM gcr.io/google-appengine/openjdk:8

ENV LANG C.UTF-8

RUN echo 34.80.189.100   www.hmotion-life.com >> /etc/hosts
RUN echo -e "\n" >> /etc/hosts
RUN echo 60.250.14.104   smsapi.mitake.com.tw >> /etc/hosts

ARG JAR_FILE=JAR_FILE_MUST_BE_SPECIFIED_AS_BUILD_ARG
COPY target/dqec.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
