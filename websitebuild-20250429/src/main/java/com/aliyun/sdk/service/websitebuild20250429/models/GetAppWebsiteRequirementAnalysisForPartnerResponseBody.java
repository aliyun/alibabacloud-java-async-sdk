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
 * {@link GetAppWebsiteRequirementAnalysisForPartnerResponseBody} extends {@link TeaModel}
 *
 * <p>GetAppWebsiteRequirementAnalysisForPartnerResponseBody</p>
 */
public class GetAppWebsiteRequirementAnalysisForPartnerResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Module")
    private Module module;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetAppWebsiteRequirementAnalysisForPartnerResponseBody(Builder builder) {
        this.module = builder.module;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAppWebsiteRequirementAnalysisForPartnerResponseBody create() {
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

        private Builder(GetAppWebsiteRequirementAnalysisForPartnerResponseBody model) {
            this.module = model.module;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The website requirement analysis result, which includes the analysis status. When the analysis is complete, the requirement analysis content and input revision identifier are returned.</p>
         */
        public Builder module(Module module) {
            this.module = module;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-1234-1234-1234-123456789ABC</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAppWebsiteRequirementAnalysisForPartnerResponseBody build() {
            return new GetAppWebsiteRequirementAnalysisForPartnerResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAppWebsiteRequirementAnalysisForPartnerResponseBody} extends {@link TeaModel}
     *
     * <p>GetAppWebsiteRequirementAnalysisForPartnerResponseBody</p>
     */
    public static class Module extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AnalysisDetail")
        private String analysisDetail;

        @com.aliyun.core.annotation.NameInMap("AnalysisStatus")
        private String analysisStatus;

        @com.aliyun.core.annotation.NameInMap("InputRevision")
        private String inputRevision;

        private Module(Builder builder) {
            this.analysisDetail = builder.analysisDetail;
            this.analysisStatus = builder.analysisStatus;
            this.inputRevision = builder.inputRevision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Module create() {
            return builder().build();
        }

        /**
         * @return analysisDetail
         */
        public String getAnalysisDetail() {
            return this.analysisDetail;
        }

        /**
         * @return analysisStatus
         */
        public String getAnalysisStatus() {
            return this.analysisStatus;
        }

        /**
         * @return inputRevision
         */
        public String getInputRevision() {
            return this.inputRevision;
        }

        public static final class Builder {
            private String analysisDetail; 
            private String analysisStatus; 
            private String inputRevision; 

            private Builder() {
            } 

            private Builder(Module model) {
                this.analysisDetail = model.analysisDetail;
                this.analysisStatus = model.analysisStatus;
                this.inputRevision = model.inputRevision;
            } 

            /**
             * <p>The Markdown content of the website requirement analysis for the original customer website building conversation. This field is returned only when the status is READY.</p>
             * 
             * <strong>example:</strong>
             * <p>Build a corporate website to showcase products and contact information</p>
             */
            public Builder analysisDetail(String analysisDetail) {
                this.analysisDetail = analysisDetail;
                return this;
            }

            /**
             * <p>The analysis status. Valid values:</p>
             * <ul>
             * <li>READY: The analysis is completed.</li>
             * <li>EMPTY: No customer history is available.</li>
             * <li>PENDING: The analysis is in progress. You can query the same instance later.</li>
             * <li>FAILED: The analysis failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder analysisStatus(String analysisStatus) {
                this.analysisStatus = analysisStatus;
                return this;
            }

            /**
             * <p>The customer input revision identifier. This field is returned only when the status is READY.</p>
             * 
             * <strong>example:</strong>
             * <p>rev-1</p>
             */
            public Builder inputRevision(String inputRevision) {
                this.inputRevision = inputRevision;
                return this;
            }

            public Module build() {
                return new Module(this);
            } 

        } 

    }
}
