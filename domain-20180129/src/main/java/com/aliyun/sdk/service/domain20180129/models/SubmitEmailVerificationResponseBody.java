// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.domain20180129.models;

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
 * {@link SubmitEmailVerificationResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitEmailVerificationResponseBody</p>
 */
public class SubmitEmailVerificationResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ExistList")
    private java.util.List<ExistList> existList;

    @com.aliyun.core.annotation.NameInMap("FailList")
    private java.util.List<FailList> failList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SuccessList")
    private java.util.List<SuccessList> successList;

    private SubmitEmailVerificationResponseBody(Builder builder) {
        this.existList = builder.existList;
        this.failList = builder.failList;
        this.requestId = builder.requestId;
        this.successList = builder.successList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitEmailVerificationResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return existList
     */
    public java.util.List<ExistList> getExistList() {
        return this.existList;
    }

    /**
     * @return failList
     */
    public java.util.List<FailList> getFailList() {
        return this.failList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return successList
     */
    public java.util.List<SuccessList> getSuccessList() {
        return this.successList;
    }

    public static final class Builder {
        private java.util.List<ExistList> existList; 
        private java.util.List<FailList> failList; 
        private String requestId; 
        private java.util.List<SuccessList> successList; 

        private Builder() {
        } 

        private Builder(SubmitEmailVerificationResponseBody model) {
            this.existList = model.existList;
            this.failList = model.failList;
            this.requestId = model.requestId;
            this.successList = model.successList;
        } 

        /**
         * <p>The list of email addresses for which verification emails already exist.</p>
         */
        public Builder existList(java.util.List<ExistList> existList) {
            this.existList = existList;
            return this;
        }

        /**
         * <p>The list of email addresses for which verification emails failed to be sent.</p>
         */
        public Builder failList(java.util.List<FailList> failList) {
            this.failList = failList;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>E2A8A5EF-DF8A-4C48-8FD4-9F6BD71AB26D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of email addresses for which verification emails were successfully sent.</p>
         */
        public Builder successList(java.util.List<SuccessList> successList) {
            this.successList = successList;
            return this;
        }

        public SubmitEmailVerificationResponseBody build() {
            return new SubmitEmailVerificationResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SubmitEmailVerificationResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitEmailVerificationResponseBody</p>
     */
    public static class ExistList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("Email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        private ExistList(Builder builder) {
            this.code = builder.code;
            this.email = builder.email;
            this.message = builder.message;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExistList create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return email
         */
        public String getEmail() {
            return this.email;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        public static final class Builder {
            private String code; 
            private String email; 
            private String message; 

            private Builder() {
            } 

            private Builder(ExistList model) {
                this.code = model.code;
                this.email = model.email;
                this.message = model.message;
            } 

            /**
             * <p>The returned code.</p>
             * 
             * <strong>example:</strong>
             * <p>SendTokenQuotaExceeded</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The email address to be verified.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:username@example.com">username@example.com</a></p>
             */
            public Builder email(String email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The returned message.</p>
             * 
             * <strong>example:</strong>
             * <p>The maximum number of attempts allowed to send the email verification link is exceeded.</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            public ExistList build() {
                return new ExistList(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitEmailVerificationResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitEmailVerificationResponseBody</p>
     */
    public static class FailList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("Email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        private FailList(Builder builder) {
            this.code = builder.code;
            this.email = builder.email;
            this.message = builder.message;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FailList create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return email
         */
        public String getEmail() {
            return this.email;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        public static final class Builder {
            private String code; 
            private String email; 
            private String message; 

            private Builder() {
            } 

            private Builder(FailList model) {
                this.code = model.code;
                this.email = model.email;
                this.message = model.message;
            } 

            /**
             * <p>The returned code.</p>
             * 
             * <strong>example:</strong>
             * <p>SendTokenQuotaExceeded</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The email address to be verified.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:username@example.com">username@example.com</a></p>
             */
            public Builder email(String email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The returned message.</p>
             * 
             * <strong>example:</strong>
             * <p>The maximum number of attempts allowed to send the email verification link is exceeded</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            public FailList build() {
                return new FailList(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitEmailVerificationResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitEmailVerificationResponseBody</p>
     */
    public static class SuccessList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("Email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        private SuccessList(Builder builder) {
            this.code = builder.code;
            this.email = builder.email;
            this.message = builder.message;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuccessList create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return email
         */
        public String getEmail() {
            return this.email;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        public static final class Builder {
            private String code; 
            private String email; 
            private String message; 

            private Builder() {
            } 

            private Builder(SuccessList model) {
                this.code = model.code;
                this.email = model.email;
                this.message = model.message;
            } 

            /**
             * <p>The returned code.</p>
             * 
             * <strong>example:</strong>
             * <p>Success</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The email address to be verified.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:username@example.com">username@example.com</a></p>
             */
            public Builder email(String email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The returned message.</p>
             * 
             * <strong>example:</strong>
             * <p>Success</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            public SuccessList build() {
                return new SuccessList(this);
            } 

        } 

    }
}
