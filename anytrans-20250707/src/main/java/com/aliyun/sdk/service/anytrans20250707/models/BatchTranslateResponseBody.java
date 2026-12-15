// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.anytrans20250707.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link BatchTranslateResponseBody} extends {@link TeaModel}
 *
 * <p>BatchTranslateResponseBody</p>
 */
public class BatchTranslateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private String httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private BatchTranslateResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchTranslateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public String getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(BatchTranslateResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The response status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(String httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID used to trace the API call.</p>
         * 
         * <strong>example:</strong>
         * <p>3BE338D3-16B1-513F-8DD2-57C8528DEAAA</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the API call was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public BatchTranslateResponseBody build() {
            return new BatchTranslateResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link BatchTranslateResponseBody} extends {@link TeaModel}
     *
     * <p>BatchTranslateResponseBody</p>
     */
    public static class Usage extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("inputTokens")
        private Long inputTokens;

        @com.aliyun.core.annotation.NameInMap("outputTokens")
        private Long outputTokens;

        @com.aliyun.core.annotation.NameInMap("totalTokens")
        private Long totalTokens;

        private Usage(Builder builder) {
            this.inputTokens = builder.inputTokens;
            this.outputTokens = builder.outputTokens;
            this.totalTokens = builder.totalTokens;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Usage create() {
            return builder().build();
        }

        /**
         * @return inputTokens
         */
        public Long getInputTokens() {
            return this.inputTokens;
        }

        /**
         * @return outputTokens
         */
        public Long getOutputTokens() {
            return this.outputTokens;
        }

        /**
         * @return totalTokens
         */
        public Long getTotalTokens() {
            return this.totalTokens;
        }

        public static final class Builder {
            private Long inputTokens; 
            private Long outputTokens; 
            private Long totalTokens; 

            private Builder() {
            } 

            private Builder(Usage model) {
                this.inputTokens = model.inputTokens;
                this.outputTokens = model.outputTokens;
                this.totalTokens = model.totalTokens;
            } 

            /**
             * <p>The number of input tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>53</p>
             */
            public Builder inputTokens(Long inputTokens) {
                this.inputTokens = inputTokens;
                return this;
            }

            /**
             * <p>The number of output tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder outputTokens(Long outputTokens) {
                this.outputTokens = outputTokens;
                return this;
            }

            /**
             * <p>The total number of tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>61</p>
             */
            public Builder totalTokens(Long totalTokens) {
                this.totalTokens = totalTokens;
                return this;
            }

            public Usage build() {
                return new Usage(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchTranslateResponseBody} extends {@link TeaModel}
     *
     * <p>BatchTranslateResponseBody</p>
     */
    public static class TranslationList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private Long code;

        @com.aliyun.core.annotation.NameInMap("detectedLang")
        private String detectedLang;

        @com.aliyun.core.annotation.NameInMap("index")
        private String index;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("translation")
        private String translation;

        @com.aliyun.core.annotation.NameInMap("usage")
        private Usage usage;

        private TranslationList(Builder builder) {
            this.code = builder.code;
            this.detectedLang = builder.detectedLang;
            this.index = builder.index;
            this.message = builder.message;
            this.translation = builder.translation;
            this.usage = builder.usage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TranslationList create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public Long getCode() {
            return this.code;
        }

        /**
         * @return detectedLang
         */
        public String getDetectedLang() {
            return this.detectedLang;
        }

        /**
         * @return index
         */
        public String getIndex() {
            return this.index;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return translation
         */
        public String getTranslation() {
            return this.translation;
        }

        /**
         * @return usage
         */
        public Usage getUsage() {
            return this.usage;
        }

        public static final class Builder {
            private Long code; 
            private String detectedLang; 
            private String index; 
            private String message; 
            private String translation; 
            private Usage usage; 

            private Builder() {
            } 

            private Builder(TranslationList model) {
                this.code = model.code;
                this.detectedLang = model.detectedLang;
                this.index = model.index;
                this.message = model.message;
                this.translation = model.translation;
                this.usage = model.usage;
            } 

            /**
             * <p>The response status code.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder code(Long code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The automatically detected source language code.</p>
             * 
             * <strong>example:</strong>
             * <p>zh</p>
             */
            public Builder detectedLang(String detectedLang) {
                this.detectedLang = detectedLang;
                return this;
            }

            /**
             * <p>The index of the translation result.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder index(String index) {
                this.index = index;
                return this;
            }

            /**
             * <p>The response message.</p>
             * 
             * <strong>example:</strong>
             * <p>OK</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The translation result corresponding to the index.</p>
             * 
             * <strong>example:</strong>
             * <p>What will the weather be like tomorrow?</p>
             */
            public Builder translation(String translation) {
                this.translation = translation;
                return this;
            }

            /**
             * <p>The token usage.</p>
             */
            public Builder usage(Usage usage) {
                this.usage = usage;
                return this;
            }

            public TranslationList build() {
                return new TranslationList(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchTranslateResponseBody} extends {@link TeaModel}
     *
     * <p>BatchTranslateResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("translationList")
        private java.util.List<TranslationList> translationList;

        private Data(Builder builder) {
            this.translationList = builder.translationList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return translationList
         */
        public java.util.List<TranslationList> getTranslationList() {
            return this.translationList;
        }

        public static final class Builder {
            private java.util.List<TranslationList> translationList; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.translationList = model.translationList;
            } 

            /**
             * <p>The batch translation results.</p>
             */
            public Builder translationList(java.util.List<TranslationList> translationList) {
                this.translationList = translationList;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
