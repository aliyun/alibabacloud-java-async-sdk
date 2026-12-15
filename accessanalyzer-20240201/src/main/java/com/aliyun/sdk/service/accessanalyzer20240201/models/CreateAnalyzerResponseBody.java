// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.accessanalyzer20240201.models;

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
 * {@link CreateAnalyzerResponseBody} extends {@link TeaModel}
 *
 * <p>CreateAnalyzerResponseBody</p>
 */
public class CreateAnalyzerResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AnalyzerArn")
    private String analyzerArn;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CreateAnalyzerResponseBody(Builder builder) {
        this.analyzerArn = builder.analyzerArn;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAnalyzerResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analyzerArn
     */
    public String getAnalyzerArn() {
        return this.analyzerArn;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String analyzerArn; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateAnalyzerResponseBody model) {
            this.analyzerArn = model.analyzerArn;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The Alibaba Cloud Resource Name (ARN) of the Analyzer.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:accessanalyzer:cn-hangzhou:123456789012:analyzer/my-analyzer</p>
         */
        public Builder analyzerArn(String analyzerArn) {
            this.analyzerArn = analyzerArn;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>D1936189-2F04-56BE-868F-C06A0417E9EB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateAnalyzerResponseBody build() {
            return new CreateAnalyzerResponseBody(this);
        } 

    } 

}
