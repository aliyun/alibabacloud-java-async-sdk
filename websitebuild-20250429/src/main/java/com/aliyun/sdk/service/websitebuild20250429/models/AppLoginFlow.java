// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link AppLoginFlow} extends {@link TeaModel}
 *
 * <p>AppLoginFlow</p>
 */
public class AppLoginFlow extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ExpiresAt")
    private String expiresAt;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("Methods")
    private java.util.List<String> methods;

    @com.aliyun.core.annotation.NameInMap("Next")
    private Next next;

    private AppLoginFlow(Builder builder) {
        this.expiresAt = builder.expiresAt;
        this.id = builder.id;
        this.methods = builder.methods;
        this.next = builder.next;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AppLoginFlow create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return expiresAt
     */
    public String getExpiresAt() {
        return this.expiresAt;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return methods
     */
    public java.util.List<String> getMethods() {
        return this.methods;
    }

    /**
     * @return next
     */
    public Next getNext() {
        return this.next;
    }

    public static final class Builder {
        private String expiresAt; 
        private String id; 
        private java.util.List<String> methods; 
        private Next next; 

        private Builder() {
        } 

        private Builder(AppLoginFlow model) {
            this.expiresAt = model.expiresAt;
            this.id = model.id;
            this.methods = model.methods;
            this.next = model.next;
        } 

        /**
         * <p>The expiration time of the logon flow, in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-06T08:50:00Z</p>
         */
        public Builder expiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * <p>The logon flow ID, which is passed back as FlowId in subsequent requests.</p>
         * 
         * <strong>example:</strong>
         * <p>3ef1fb5b-ddcf-4050-b3e2-294cc8fa4538</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The allowed logon methods, with code supported in the initial version.</p>
         */
        public Builder methods(java.util.List<String> methods) {
            this.methods = methods;
            return this;
        }

        /**
         * <p>The steps that can be submitted for the current flow and their validation information. To continue the logon, select a value from <code>Steps</code> as <code>Step</code> and pass <code>Generation</code> as is to <code>ExpectedGeneration</code>. When the flow ends, <code>Steps</code> is empty.</p>
         */
        public Builder next(Next next) {
            this.next = next;
            return this;
        }

        public AppLoginFlow build() {
            return new AppLoginFlow(this);
        } 

    } 

    /**
     * 
     * {@link AppLoginFlow} extends {@link TeaModel}
     *
     * <p>AppLoginFlow</p>
     */
    public static class Next extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CodeExpiresAt")
        private String codeExpiresAt;

        @com.aliyun.core.annotation.NameInMap("Generation")
        private Integer generation;

        @com.aliyun.core.annotation.NameInMap("ResendAfterSeconds")
        private Integer resendAfterSeconds;

        @com.aliyun.core.annotation.NameInMap("Steps")
        private java.util.List<String> steps;

        private Next(Builder builder) {
            this.codeExpiresAt = builder.codeExpiresAt;
            this.generation = builder.generation;
            this.resendAfterSeconds = builder.resendAfterSeconds;
            this.steps = builder.steps;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Next create() {
            return builder().build();
        }

        /**
         * @return codeExpiresAt
         */
        public String getCodeExpiresAt() {
            return this.codeExpiresAt;
        }

        /**
         * @return generation
         */
        public Integer getGeneration() {
            return this.generation;
        }

        /**
         * @return resendAfterSeconds
         */
        public Integer getResendAfterSeconds() {
            return this.resendAfterSeconds;
        }

        /**
         * @return steps
         */
        public java.util.List<String> getSteps() {
            return this.steps;
        }

        public static final class Builder {
            private String codeExpiresAt; 
            private Integer generation; 
            private Integer resendAfterSeconds; 
            private java.util.List<String> steps; 

            private Builder() {
            } 

            private Builder(Next model) {
                this.codeExpiresAt = model.codeExpiresAt;
                this.generation = model.generation;
                this.resendAfterSeconds = model.resendAfterSeconds;
                this.steps = model.steps;
            } 

            /**
             * <p>The expiration time of the verification code, in ISO 8601 UTC format. This is returned only during the challenge stage.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-06T08:45:00Z</p>
             */
            public Builder codeExpiresAt(String codeExpiresAt) {
                this.codeExpiresAt = codeExpiresAt;
                return this;
            }

            /**
             * <p>The current verification code generation, which is initially 0. Pass it as is to ExpectedGeneration when submitting the next step.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder generation(Integer generation) {
                this.generation = generation;
                return this;
            }

            /**
             * <p>The remaining seconds until a code can be resent. This is returned when a code-sending step already exists.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder resendAfterSeconds(Integer resendAfterSeconds) {
                this.resendAfterSeconds = resendAfterSeconds;
                return this;
            }

            /**
             * <p>The submittable steps for the current stage. Resending still requires meeting the cooldown period. An empty array is returned in the terminal state.</p>
             */
            public Builder steps(java.util.List<String> steps) {
                this.steps = steps;
                return this;
            }

            public Next build() {
                return new Next(this);
            } 

        } 

    }
}
