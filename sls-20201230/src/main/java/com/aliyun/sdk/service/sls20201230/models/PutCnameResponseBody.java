// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link PutCnameResponseBody} extends {@link TeaModel}
 *
 * <p>PutCnameResponseBody</p>
 */
public class PutCnameResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("certIdentifier")
    private String certIdentifier;

    private PutCnameResponseBody(Builder builder) {
        this.certIdentifier = builder.certIdentifier;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PutCnameResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return certIdentifier
     */
    public String getCertIdentifier() {
        return this.certIdentifier;
    }

    public static final class Builder {
        private String certIdentifier; 

        private Builder() {
        } 

        private Builder(PutCnameResponseBody model) {
            this.certIdentifier = model.certIdentifier;
        } 

        /**
         * <p>The unique identifier of the associated certificate in Alibaba Cloud Certificate Management Service. This parameter is returned only when the managed certificate is associated through <code>certIdentifier</code> in the current request. In other modes, an empty JSON object <code>{}</code> is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-cn-hangzhou</p>
         */
        public Builder certIdentifier(String certIdentifier) {
            this.certIdentifier = certIdentifier;
            return this;
        }

        public PutCnameResponseBody build() {
            return new PutCnameResponseBody(this);
        } 

    } 

}
