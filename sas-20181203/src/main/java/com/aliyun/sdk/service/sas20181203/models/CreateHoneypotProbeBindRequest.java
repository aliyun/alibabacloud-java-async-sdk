// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link CreateHoneypotProbeBindRequest} extends {@link RequestModel}
 *
 * <p>CreateHoneypotProbeBindRequest</p>
 */
public class CreateHoneypotProbeBindRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BindPortList")
    private java.util.List<BindPortList> bindPortList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HoneypotId")
    private String honeypotId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProbeId")
    private String probeId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceIpList")
    private java.util.List<String> serviceIpList;

    private CreateHoneypotProbeBindRequest(Builder builder) {
        super(builder);
        this.bindPortList = builder.bindPortList;
        this.honeypotId = builder.honeypotId;
        this.lang = builder.lang;
        this.probeId = builder.probeId;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.serviceIpList = builder.serviceIpList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateHoneypotProbeBindRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bindPortList
     */
    public java.util.List<BindPortList> getBindPortList() {
        return this.bindPortList;
    }

    /**
     * @return honeypotId
     */
    public String getHoneypotId() {
        return this.honeypotId;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return probeId
     */
    public String getProbeId() {
        return this.probeId;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return serviceIpList
     */
    public java.util.List<String> getServiceIpList() {
        return this.serviceIpList;
    }

    public static final class Builder extends Request.Builder<CreateHoneypotProbeBindRequest, Builder> {
        private java.util.List<BindPortList> bindPortList; 
        private String honeypotId; 
        private String lang; 
        private String probeId; 
        private Long resourceDirectoryAccountId; 
        private java.util.List<String> serviceIpList; 

        private Builder() {
            super();
        } 

        private Builder(CreateHoneypotProbeBindRequest request) {
            super(request);
            this.bindPortList = request.bindPortList;
            this.honeypotId = request.honeypotId;
            this.lang = request.lang;
            this.probeId = request.probeId;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.serviceIpList = request.serviceIpList;
        } 

        /**
         * <p>The list of bound ports.</p>
         */
        public Builder bindPortList(java.util.List<BindPortList> bindPortList) {
            this.putQueryParameter("BindPortList", bindPortList);
            this.bindPortList = bindPortList;
            return this;
        }

        /**
         * <p>The honeypot ID.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListHoneypot~~">ListHoneypot</a> operation to obtain this value.
         * This parameter is required. If you do not specify this parameter, the API returns InternalError(400).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>dba7d44775be8e0e5888ee3b1a62554a93d2512247cabc38ddeac17a3b3f****</p>
         */
        public Builder honeypotId(String honeypotId) {
            this.putQueryParameter("HoneypotId", honeypotId);
            this.honeypotId = honeypotId;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese</li>
         * <li><strong>en</strong>: English</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The probe ID.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListHoneypotProbe~~">ListHoneypotProbe</a> operation to obtain this parameter.
         * This parameter is required. If you do not specify this parameter, the API returns InvalidParam(400).</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>36bad711-d1ac-4419-ac68-c1aa280f****</p>
         */
        public Builder probeId(String probeId) {
            this.putQueryParameter("ProbeId", probeId);
            this.probeId = probeId;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The list of listening IP addresses.</p>
         */
        public Builder serviceIpList(java.util.List<String> serviceIpList) {
            this.putQueryParameter("ServiceIpList", serviceIpList);
            this.serviceIpList = serviceIpList;
            return this;
        }

        @Override
        public CreateHoneypotProbeBindRequest build() {
            return new CreateHoneypotProbeBindRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateHoneypotProbeBindRequest} extends {@link TeaModel}
     *
     * <p>CreateHoneypotProbeBindRequest</p>
     */
    public static class BindPortList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BindPort")
        private Boolean bindPort;

        @com.aliyun.core.annotation.NameInMap("EndPort")
        private Integer endPort;

        @com.aliyun.core.annotation.NameInMap("Fixed")
        private Boolean fixed;

        @com.aliyun.core.annotation.NameInMap("Proto")
        private String proto;

        @com.aliyun.core.annotation.NameInMap("StartPort")
        private Integer startPort;

        @com.aliyun.core.annotation.NameInMap("TargetPort")
        private Integer targetPort;

        private BindPortList(Builder builder) {
            this.bindPort = builder.bindPort;
            this.endPort = builder.endPort;
            this.fixed = builder.fixed;
            this.proto = builder.proto;
            this.startPort = builder.startPort;
            this.targetPort = builder.targetPort;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BindPortList create() {
            return builder().build();
        }

        /**
         * @return bindPort
         */
        public Boolean getBindPort() {
            return this.bindPort;
        }

        /**
         * @return endPort
         */
        public Integer getEndPort() {
            return this.endPort;
        }

        /**
         * @return fixed
         */
        public Boolean getFixed() {
            return this.fixed;
        }

        /**
         * @return proto
         */
        public String getProto() {
            return this.proto;
        }

        /**
         * @return startPort
         */
        public Integer getStartPort() {
            return this.startPort;
        }

        /**
         * @return targetPort
         */
        public Integer getTargetPort() {
            return this.targetPort;
        }

        public static final class Builder {
            private Boolean bindPort; 
            private Integer endPort; 
            private Boolean fixed; 
            private String proto; 
            private Integer startPort; 
            private Integer targetPort; 

            private Builder() {
            } 

            private Builder(BindPortList model) {
                this.bindPort = model.bindPort;
                this.endPort = model.endPort;
                this.fixed = model.fixed;
                this.proto = model.proto;
                this.startPort = model.startPort;
                this.targetPort = model.targetPort;
            } 

            /**
             * <p>Specifies whether to bind the port. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Yes.</li>
             * <li><strong>false</strong>: No.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder bindPort(Boolean bindPort) {
                this.bindPort = bindPort;
                return this;
            }

            /**
             * <p>The end port for probe listening.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder endPort(Integer endPort) {
                this.endPort = endPort;
                return this;
            }

            /**
             * <p>Specifies whether the port is fixed. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Yes.</li>
             * <li><strong>false</strong>: No.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder fixed(Boolean fixed) {
                this.fixed = fixed;
                return this;
            }

            /**
             * <p>The protocol type. Valid values:</p>
             * <ul>
             * <li><strong>tcp</strong>: TCP.</li>
             * <li><strong>udp</strong>: UDP.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>tcp</p>
             */
            public Builder proto(String proto) {
                this.proto = proto;
                return this;
            }

            /**
             * <p>The start port for probe listening.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder startPort(Integer startPort) {
                this.startPort = startPort;
                return this;
            }

            /**
             * <p>The destination port.</p>
             * 
             * <strong>example:</strong>
             * <p>8080</p>
             */
            public Builder targetPort(Integer targetPort) {
                this.targetPort = targetPort;
                return this;
            }

            public BindPortList build() {
                return new BindPortList(this);
            } 

        } 

    }
}
