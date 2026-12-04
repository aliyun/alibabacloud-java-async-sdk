// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link DescribeVulDetailsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeVulDetailsResponseBody</p>
 */
public class DescribeVulDetailsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Cves")
    private java.util.List<Cves> cves;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeVulDetailsResponseBody(Builder builder) {
        this.cves = builder.cves;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeVulDetailsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cves
     */
    public java.util.List<Cves> getCves() {
        return this.cves;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Cves> cves; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeVulDetailsResponseBody model) {
            this.cves = model.cves;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The array of vulnerability details.</p>
         */
        public Builder cves(java.util.List<Cves> cves) {
            this.cves = cves;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeVulDetailsResponseBody build() {
            return new DescribeVulDetailsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeVulDetailsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeVulDetailsResponseBody</p>
     */
    public static class Cves extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CveId")
        private String cveId;

        @com.aliyun.core.annotation.NameInMap("CvssScore")
        private String cvssScore;

        @com.aliyun.core.annotation.NameInMap("Summary")
        private String summary;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private Cves(Builder builder) {
            this.cveId = builder.cveId;
            this.cvssScore = builder.cvssScore;
            this.summary = builder.summary;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Cves create() {
            return builder().build();
        }

        /**
         * @return cveId
         */
        public String getCveId() {
            return this.cveId;
        }

        /**
         * @return cvssScore
         */
        public String getCvssScore() {
            return this.cvssScore;
        }

        /**
         * @return summary
         */
        public String getSummary() {
            return this.summary;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String cveId; 
            private String cvssScore; 
            private String summary; 
            private String title; 

            private Builder() {
            } 

            private Builder(Cves model) {
                this.cveId = model.cveId;
                this.cvssScore = model.cvssScore;
                this.summary = model.summary;
                this.title = model.title;
            } 

            /**
             * <p>The CVE ID.</p>
             * 
             * <strong>example:</strong>
             * <p>CVE-2017-6***</p>
             */
            public Builder cveId(String cveId) {
                this.cveId = cveId;
                return this;
            }

            /**
             * <p>The Common Vulnerability Scoring System (CVSS) score of the vulnerability, which evaluates the severity of the vulnerability. A higher score indicates a more severe vulnerability. Valid values: 0 to 10.</p>
             * 
             * <strong>example:</strong>
             * <p>9.1</p>
             */
            public Builder cvssScore(String cvssScore) {
                this.cvssScore = cvssScore;
                return this;
            }

            /**
             * <p>The vulnerability summary.</p>
             * 
             * <strong>example:</strong>
             * <p>This update makes quality improvements to the servicing stack, which is the component that installs Windows updates. Servicing stack updates (SSUs) ensure that you have a robust and reliable servicing stack so that your devices can receive and install Microsoft updates</p>
             */
            public Builder summary(String summary) {
                this.summary = summary;
                return this;
            }

            /**
             * <p>The vulnerability title.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-05 Servicing Stack Update for Windows Server 2019 for x64-based Systems (KB5003243)</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public Cves build() {
                return new Cves(this);
            } 

        } 

    }
}
