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
 * {@link CreateDesignLoginTicketForPartnerResponseBody} extends {@link TeaModel}
 *
 * <p>CreateDesignLoginTicketForPartnerResponseBody</p>
 */
public class CreateDesignLoginTicketForPartnerResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Module")
    private Module module;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CreateDesignLoginTicketForPartnerResponseBody(Builder builder) {
        this.module = builder.module;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDesignLoginTicketForPartnerResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return module
     */
    public Module getModule() {
        return this.module;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Module module; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateDesignLoginTicketForPartnerResponseBody model) {
            this.module = model.module;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The short-term password-free login information for the designer returned when the link is successfully issued.</p>
         */
        public Builder module(Module module) {
            this.module = module;
            return this;
        }

        /**
         * <p>The unique identifier of the current OpenAPI request. This ID is used for log troubleshooting and joint debugging.</p>
         * 
         * <strong>example:</strong>
         * <p>4F795B1E-6214-4B2F-8D98-308C1CD0A6DA</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateDesignLoginTicketForPartnerResponseBody build() {
            return new CreateDesignLoginTicketForPartnerResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateDesignLoginTicketForPartnerResponseBody} extends {@link TeaModel}
     *
     * <p>CreateDesignLoginTicketForPartnerResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("LoginUrl")
        private String loginUrl;

        private Module(Builder builder) {
            this.loginUrl = builder.loginUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return loginUrl
         */
        public String getLoginUrl() {
            return this.loginUrl;
        }

        public static final class Builder {
            private String loginUrl; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.loginUrl = model.loginUrl;
            } 

            /**
             * <p>The complete HTTPS password-free login URL of the designer workbench, which includes a short-term ticket. This URL is used for direct browser redirection. Do not record the original URL in logs.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://workbench.example.com/wxz/launch?website_ticket=demo-only-design-ticket&siteId=WS20261218000000000001">https://workbench.example.com/wxz/launch?website_ticket=demo-only-design-ticket&amp;siteId=WS20261218000000000001</a></p>
             */
            public Builder loginUrl(String loginUrl) {
                this.loginUrl = loginUrl;
                return this;
            }

            public Module build() {
                return new Module(this);
            } 

        } 

    }
}
