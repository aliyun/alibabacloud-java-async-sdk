// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.realtranslationagent20260622.models;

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
 * {@link GetTranslatedFileUrlResponseBody} extends {@link TeaModel}
 *
 * <p>GetTranslatedFileUrlResponseBody</p>
 */
public class GetTranslatedFileUrlResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetTranslatedFileUrlResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTranslatedFileUrlResponseBody create() {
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
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetTranslatedFileUrlResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The return code.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The business data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The return message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>18D108E8-9625-5A26-BF0C-23EA0A2646B3</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetTranslatedFileUrlResponseBody build() {
            return new GetTranslatedFileUrlResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetTranslatedFileUrlResponseBody} extends {@link TeaModel}
     *
     * <p>GetTranslatedFileUrlResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DownloadUrl")
        private String downloadUrl;

        @com.aliyun.core.annotation.NameInMap("ExpireTime")
        private Long expireTime;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("SubtitleAssFileName")
        private String subtitleAssFileName;

        @com.aliyun.core.annotation.NameInMap("SubtitleAssUrl")
        private String subtitleAssUrl;

        @com.aliyun.core.annotation.NameInMap("SubtitleSrtFileName")
        private String subtitleSrtFileName;

        @com.aliyun.core.annotation.NameInMap("SubtitleSrtUrl")
        private String subtitleSrtUrl;

        @com.aliyun.core.annotation.NameInMap("TopUpRequired")
        private Boolean topUpRequired;

        private Data(Builder builder) {
            this.downloadUrl = builder.downloadUrl;
            this.expireTime = builder.expireTime;
            this.fileName = builder.fileName;
            this.subtitleAssFileName = builder.subtitleAssFileName;
            this.subtitleAssUrl = builder.subtitleAssUrl;
            this.subtitleSrtFileName = builder.subtitleSrtFileName;
            this.subtitleSrtUrl = builder.subtitleSrtUrl;
            this.topUpRequired = builder.topUpRequired;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return downloadUrl
         */
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        /**
         * @return expireTime
         */
        public Long getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return subtitleAssFileName
         */
        public String getSubtitleAssFileName() {
            return this.subtitleAssFileName;
        }

        /**
         * @return subtitleAssUrl
         */
        public String getSubtitleAssUrl() {
            return this.subtitleAssUrl;
        }

        /**
         * @return subtitleSrtFileName
         */
        public String getSubtitleSrtFileName() {
            return this.subtitleSrtFileName;
        }

        /**
         * @return subtitleSrtUrl
         */
        public String getSubtitleSrtUrl() {
            return this.subtitleSrtUrl;
        }

        /**
         * @return topUpRequired
         */
        public Boolean getTopUpRequired() {
            return this.topUpRequired;
        }

        public static final class Builder {
            private String downloadUrl; 
            private Long expireTime; 
            private String fileName; 
            private String subtitleAssFileName; 
            private String subtitleAssUrl; 
            private String subtitleSrtFileName; 
            private String subtitleSrtUrl; 
            private Boolean topUpRequired; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.downloadUrl = model.downloadUrl;
                this.expireTime = model.expireTime;
                this.fileName = model.fileName;
                this.subtitleAssFileName = model.subtitleAssFileName;
                this.subtitleAssUrl = model.subtitleAssUrl;
                this.subtitleSrtFileName = model.subtitleSrtFileName;
                this.subtitleSrtUrl = model.subtitleSrtUrl;
                this.topUpRequired = model.topUpRequired;
            } 

            /**
             * <p>The file download URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://gtm-translate-service-prod.oss-cn-zhangjiakou.aliyuncs.com/translations/replaced/a_file_992736840.pptx?Expires=1782738716&OSSAccessKeyId=STS.NZm6TgFWU2sgpBxs2UD154B9w&Signature=uPORIIsYjiwRFzoyNUN8Htnwdfc%3D&security-token=CAIS3gJ1q6Ft5B2yfSjIr5nYfe7Tq4h0hbGMcmTJlzIASL4Z24eSlTz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb4woBanWd08%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3spTPvXvGd22tMCfkrqw7Ahz2PACvRGM5dh0AbW042tZHwaHNHYcJrPu9YH1QLobvGc7TkCSYBIdG7lRJ8EPtayyu0U3F2gASJGhqAATkIHCzHZWyr%2F8WJFcinsIxuI8iYoH3pOTZ2HJgDW38Zbu0NqMZmH%2BbRahVPiN7s4ckYmF50hCbgXt%2BdD9R6jB%2BkNufrVtN%2FAVgRMLOeEn2FZF0CCLlyjaIqq8QIxaPpDSLxpV6wZSh5enenoKm%2B1wunWRdd0gwG03k%2F4RCcDbb%2FIAA%3D">https://gtm-translate-service-prod.oss-cn-zhangjiakou.aliyuncs.com/translations/replaced/a_file_992736840.pptx?Expires=1782738716&amp;OSSAccessKeyId=STS.NZm6TgFWU2sgpBxs2UD154B9w&amp;Signature=uPORIIsYjiwRFzoyNUN8Htnwdfc%3D&amp;security-token=CAIS3gJ1q6Ft5B2yfSjIr5nYfe7Tq4h0hbGMcmTJlzIASL4Z24eSlTz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb4woBanWd08%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3spTPvXvGd22tMCfkrqw7Ahz2PACvRGM5dh0AbW042tZHwaHNHYcJrPu9YH1QLobvGc7TkCSYBIdG7lRJ8EPtayyu0U3F2gASJGhqAATkIHCzHZWyr%2F8WJFcinsIxuI8iYoH3pOTZ2HJgDW38Zbu0NqMZmH%2BbRahVPiN7s4ckYmF50hCbgXt%2BdD9R6jB%2BkNufrVtN%2FAVgRMLOeEn2FZF0CCLlyjaIqq8QIxaPpDSLxpV6wZSh5enenoKm%2B1wunWRdd0gwG03k%2F4RCcDbb%2FIAA%3D</a></p>
             */
            public Builder downloadUrl(String downloadUrl) {
                this.downloadUrl = downloadUrl;
                return this;
            }

            /**
             * <p>The expiration time. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1774147442</p>
             */
            public Builder expireTime(Long expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>The name of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>translated_a_file.pptx</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The ASS file name.</p>
             * 
             * <strong>example:</strong>
             * <p>source (16).ass</p>
             */
            public Builder subtitleAssFileName(String subtitleAssFileName) {
                this.subtitleAssFileName = subtitleAssFileName;
                return this;
            }

            /**
             * <p>The ASS download URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://gtm-translate-service-pre.oss-cn-zhangjiakou.aliyuncs.com/video-translate/subtitle/vt-51870/final.ass?Expires=1798536698&OSSAccessKeyId=STS.jq4DD8Z67V6VgPgHXU3duaCZP&Signature=9IBfMv5Qa09uwTtGGMJWixsUBD0%3D&response-content-disposition=attachment%3B%20filename%3D%22%3D%3FUTF-8%3FQ%3Fsource_%2816%29.ass%3F%3D%22%3B%20filename%2A%3DUTF-8%27%27source%2520%252816%2529.ass&security-token=CAIS4AJ1q6Ft5B2yfSjIi7KBD%2F6Mt%2BkW4fS9ZXbWrFgAP%2BtZjobxsjz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb43IaZUDA1M%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3upTPvXvGd22tMCfnLKtSLbj%2FAUkhq%2FxoRZDvsOJGp8k7co%2FvTJGN9OGj%2FMHO0DrgBNCNbzrF2rmTzOlx7RXREhChzX0JSE8q%2BGsduGoABDVEFSVpy9q1767pcyiwTgM%2FAnr34kF%2FJgKs0YHBXX%2BK%2F4Pmp7ETg1kx0ctlN%2FTfkDON9qJpslG88aDodJ8UG0vAavX0jMac15lyc9PRXX3ejYTPl%2Fn2Q3C6wDkf6f68Sbui3ruCPLy%2FbK3ZZmWHi1hbXCWGNWg%2FHq1ZOa%2BzUclUgAA%3D%3D">https://gtm-translate-service-pre.oss-cn-zhangjiakou.aliyuncs.com/video-translate/subtitle/vt-51870/final.ass?Expires=1798536698&amp;OSSAccessKeyId=STS.jq4DD8Z67V6VgPgHXU3duaCZP&amp;Signature=9IBfMv5Qa09uwTtGGMJWixsUBD0%3D&amp;response-content-disposition=attachment%3B%20filename%3D%22%3D%3FUTF-8%3FQ%3Fsource_%2816%29.ass%3F%3D%22%3B%20filename%2A%3DUTF-8%27%27source%2520%252816%2529.ass&amp;security-token=CAIS4AJ1q6Ft5B2yfSjIi7KBD%2F6Mt%2BkW4fS9ZXbWrFgAP%2BtZjobxsjz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb43IaZUDA1M%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3upTPvXvGd22tMCfnLKtSLbj%2FAUkhq%2FxoRZDvsOJGp8k7co%2FvTJGN9OGj%2FMHO0DrgBNCNbzrF2rmTzOlx7RXREhChzX0JSE8q%2BGsduGoABDVEFSVpy9q1767pcyiwTgM%2FAnr34kF%2FJgKs0YHBXX%2BK%2F4Pmp7ETg1kx0ctlN%2FTfkDON9qJpslG88aDodJ8UG0vAavX0jMac15lyc9PRXX3ejYTPl%2Fn2Q3C6wDkf6f68Sbui3ruCPLy%2FbK3ZZmWHi1hbXCWGNWg%2FHq1ZOa%2BzUclUgAA%3D%3D</a></p>
             */
            public Builder subtitleAssUrl(String subtitleAssUrl) {
                this.subtitleAssUrl = subtitleAssUrl;
                return this;
            }

            /**
             * <p>The SRT file name.</p>
             * 
             * <strong>example:</strong>
             * <p>source (16).srt</p>
             */
            public Builder subtitleSrtFileName(String subtitleSrtFileName) {
                this.subtitleSrtFileName = subtitleSrtFileName;
                return this;
            }

            /**
             * <p>The SRT download URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://gtm-translate-service-pre.oss-cn-zhangjiakou.aliyuncs.com/video-translate/subtitle/vt-51870/final.srt?Expires=1798536698&OSSAccessKeyId=STS.jq4DD8Z67V6VgPgHXU3duaCZP&Signature=ZFT%2BfM4%2Be0RVAgdHMqD4LStbFG0%3D&response-content-disposition=attachment%3B%20filename%3D%22%3D%3FUTF-8%3FQ%3Fsource_%2816%29.srt%3F%3D%22%3B%20filename%2A%3DUTF-8%27%27source%2520%252816%2529.srt&security-token=CAIS4AJ1q6Ft5B2yfSjIi7KBD%2F6Mt%2BkW4fS9ZXbWrFgAP%2BtZjobxsjz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb43IaZUDA1M%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3upTPvXvGd22tMCfnLKtSLbj%2FAUkhq%2FxoRZDvsOJGp8k7co%2FvTJGN9OGj%2FMHO0DrgBNCNbzrF2rmTzOlx7RXREhChzX0JSE8q%2BGsduGoABDVEFSVpy9q1767pcyiwTgM%2FAnr34kF%2FJgKs0YHBXX%2BK%2F4Pmp7ETg1kx0ctlN%2FTfkDON9qJpslG88aDodJ8UG0vAavX0jMac15lyc9PRXX3ejYTPl%2Fn2Q3C6wDkf6f68Sbui3ruCPLy%2FbK3ZZmWHi1hbXCWGNWg%2FHq1ZOa%2BzUclUgAA%3D%3D">https://gtm-translate-service-pre.oss-cn-zhangjiakou.aliyuncs.com/video-translate/subtitle/vt-51870/final.srt?Expires=1798536698&amp;OSSAccessKeyId=STS.jq4DD8Z67V6VgPgHXU3duaCZP&amp;Signature=ZFT%2BfM4%2Be0RVAgdHMqD4LStbFG0%3D&amp;response-content-disposition=attachment%3B%20filename%3D%22%3D%3FUTF-8%3FQ%3Fsource_%2816%29.srt%3F%3D%22%3B%20filename%2A%3DUTF-8%27%27source%2520%252816%2529.srt&amp;security-token=CAIS4AJ1q6Ft5B2yfSjIi7KBD%2F6Mt%2BkW4fS9ZXbWrFgAP%2BtZjobxsjz2IHhMf3FtAuwft%2FU0mWFW7foSlrp6SJtIXleCZtF94oxN9h2gb4fb43IaZUDA1M%2FLI3OaLjKm9u2wCryLYbGwU%2FOpbE%2B%2B5U0X6LDmdDKkckW4OJmS8%2FBOZcgWWQ%2FKBlgvRq0hRG1YpdQdKGHaONu0LxfumRCwNkdzvRdmgm4NgsbWgO%2Fks0OC1ACnmrdM%2FdupesL0MPMBZskvD42Hu8VtbbfE3SJq7BxHybx7lqQs%2B02c5onGWwQKv0zfYrGJo4M0cF9jLqcmHutYtvH6jvlxpuGWjInt1RdGMKRHXj7YAZy63dDYCHRtm2ect12R0R3upTPvXvGd22tMCfnLKtSLbj%2FAUkhq%2FxoRZDvsOJGp8k7co%2FvTJGN9OGj%2FMHO0DrgBNCNbzrF2rmTzOlx7RXREhChzX0JSE8q%2BGsduGoABDVEFSVpy9q1767pcyiwTgM%2FAnr34kF%2FJgKs0YHBXX%2BK%2F4Pmp7ETg1kx0ctlN%2FTfkDON9qJpslG88aDodJ8UG0vAavX0jMac15lyc9PRXX3ejYTPl%2Fn2Q3C6wDkf6f68Sbui3ruCPLy%2FbK3ZZmWHi1hbXCWGNWg%2FHq1ZOa%2BzUclUgAA%3D%3D</a></p>
             */
            public Builder subtitleSrtUrl(String subtitleSrtUrl) {
                this.subtitleSrtUrl = subtitleSrtUrl;
                return this;
            }

            /**
             * <p>Indicates whether credits need to be topped up. A value of true indicates that the balance is insufficient during freezing. A value of false indicates that the download URL of the translated file is successfully obtained.</p>
             */
            public Builder topUpRequired(Boolean topUpRequired) {
                this.topUpRequired = topUpRequired;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
